package com.crd.lysko.rental.controller;

import com.crd.lysko.rental.exception.ReservationConflictException;
import com.crd.lysko.rental.model.Car;
import com.crd.lysko.rental.model.CarStatus;
import com.crd.lysko.rental.model.CarType;
import com.crd.lysko.rental.model.request.AddCarRequest;
import com.crd.lysko.rental.model.request.CreateReservationRequest;
import com.crd.lysko.rental.model.response.CarAdminInfo;
import com.crd.lysko.rental.service.CarService;
import org.apache.commons.lang3.RandomStringUtils;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoSpyBean;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Stream;

import static com.crd.lysko.rental.model.CarType.SEDAN;
import static com.crd.lysko.rental.model.CarType.SUV;
import static com.crd.lysko.rental.model.CarType.VAN;
import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@SpringBootTest
@ActiveProfiles("test")
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
class ReservationControllerTest
{
	@Autowired
	private ReservationController reservationController;
	@Autowired
	private CarController carController;
	@MockitoSpyBean
	private CarService carService;

	private static final Instant NOW = Instant.now();
	private static final Instant TOMORROW = NOW.plus(1, ChronoUnit.DAYS);
	private static final Instant YESTERDAY = NOW.minus(1, ChronoUnit.DAYS);
	private static final String CUSTOMER_NAME = "CUSTOMER";

	// Corner cases
	private static Stream<Arguments> intervalsAvailable()
	{
		return Stream.of(
				Arguments.of(SEDAN, NOW, 1),
				Arguments.of(SUV, TOMORROW, 0),
				Arguments.of(VAN, YESTERDAY, 2)
		);
	}

	private static Stream<Arguments> intervalsUnavailable()
	{
		return Stream.of(
				Arguments.of(TOMORROW, 1),
				Arguments.of(NOW, 2),
				Arguments.of(YESTERDAY, 3),
				Arguments.of(NOW.plus(1, ChronoUnit.MINUTES), 1),
				Arguments.of(TOMORROW.minus(1, ChronoUnit.MINUTES), 1)
		);
	}

	private Car defaultCar;

	@BeforeEach
	void setup()
	{
		var car = addCar(SEDAN);
		defaultCar = Car.builder()
				.id(car.getId())
				.type(car.getType())
				.status(car.getStatus())
				.build();
	}

	@ParameterizedTest
	@MethodSource("intervalsAvailable")
	void addReservationAvailable(CarType carType, Instant startDate, Integer numberOfDays)
	{
		addReservation(SEDAN, TOMORROW, 1);
		addCar(SUV);
		addCar(VAN);

		assertThat(reservationController.createReservation(buildReservationRequest(carType, startDate, numberOfDays)).carId()).isNotNull();
	}

	@ParameterizedTest
	@MethodSource("intervalsUnavailable")
	void addReservationUnavailable(Instant startDate, Integer numberOfDays)
	{
		when(carService.getAvailableCars(any())).thenReturn(List.of(defaultCar));

		addReservation(SEDAN, TOMORROW, 1);

		assertThrows(ReservationConflictException.class, () -> reservationController.createReservation(buildReservationRequest(SEDAN, startDate, numberOfDays)));
	}

	@Test
	void addReservationOtherCarType()
	{
		var carId = addCar(SUV).getId();
		addReservation(SEDAN, NOW, 1);
		assertThat(reservationController.createReservation(buildReservationRequest(SUV, YESTERDAY, 2)).carId()).isEqualTo(carId);
	}

	private CarAdminInfo addCar(CarType carType)
	{
		return carController.addCar(buildCarRequest(carType));
	}

	private void addReservation(CarType carType, Instant startDate, Integer numberOfDays)
	{
		reservationController.createReservation(buildReservationRequest(carType, startDate, numberOfDays));
	}

	private CreateReservationRequest buildReservationRequest(CarType carType, Instant startDate, Integer numberOfDays)
	{
		return CreateReservationRequest.builder()
				.carType(carType)
				.startTime(startDate)
				.numberOfDays(numberOfDays)
				.customerName(CUSTOMER_NAME)
				.build();
	}

	private AddCarRequest buildCarRequest(CarType type)
	{
		return AddCarRequest.builder()
				.type(type)
				.status(CarStatus.AVAILABLE)
				.plateNumber(RandomStringUtils.secure().nextAlphanumeric(5))
				.build();
	}
}