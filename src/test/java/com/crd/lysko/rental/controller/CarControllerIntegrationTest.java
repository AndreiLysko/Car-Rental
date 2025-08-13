package com.crd.lysko.rental.controller;

import com.crd.lysko.rental.model.CarStatus;
import com.crd.lysko.rental.model.CarType;
import com.crd.lysko.rental.model.request.AddCarRequest;
import com.crd.lysko.rental.model.request.CreateReservationRequest;
import org.apache.commons.lang3.RandomStringUtils;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.ActiveProfiles;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.stream.Stream;

import static com.crd.lysko.rental.model.CarType.SEDAN;
import static com.crd.lysko.rental.model.CarType.SUV;
import static com.crd.lysko.rental.model.CarType.VAN;
import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@ActiveProfiles("test")
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
class CarControllerIntegrationTest
{
	@Autowired
	private CarController controller;
	@Autowired
	private ReservationController reservationController;

	private static final Instant FUTURE_START_DATE = Instant.parse("2050-11-11T12:00:00Z");
	private static final Instant NOW = Instant.now();
	private static final Instant TOMORROW = NOW.plus(1, ChronoUnit.DAYS);
	private static final Instant DAY_AFTER_TOMORROW = TOMORROW.plus(1, ChronoUnit.DAYS);
	private static final String CUSTOMER_NAME = "CUSTOMER";

	// Corner cases
	private static Stream<Arguments> intervalsAvailable()
	{
		return Stream.of(
				Arguments.of(NOW, 1, true),
				Arguments.of(TOMORROW, 1, false),
				Arguments.of(DAY_AFTER_TOMORROW.minus(1, ChronoUnit.MINUTES), 1, false),
				Arguments.of(DAY_AFTER_TOMORROW, 1, true),
				Arguments.of(NOW, 2, false)
		);
	}

	@Test
	void testGetAvailableCars()
	{
		controller.addCar(buildCarRequest(SEDAN));
		controller.addCar(buildCarRequest(SUV));
		controller.addCar(buildCarRequest(VAN));

		assertThat(controller.getAvailableCars(SEDAN, FUTURE_START_DATE, 3)).hasSize(1);
		assertThat(controller.getAvailableCars(SUV, FUTURE_START_DATE, 3)).hasSize(1);
		assertThat(controller.getAvailableCars(VAN, FUTURE_START_DATE, 3)).hasSize(1);
	}

	@Test
	void testGetAvailableCarsWhenAllCarsReserved()
	{
		controller.addCar(buildCarRequest(SEDAN));
		controller.addCar(buildCarRequest(SEDAN));
		addOneDaySedanReservation();
		addOneDaySedanReservation();

		assertThat(controller.getAvailableCars(SEDAN, TOMORROW, 1)).isEmpty();
		assertThat(controller.getAvailableCars(SEDAN, NOW, 10)).isEmpty();
	}

	@Test
	void testGetAvailableCarsSeveralCarsAvailable()
	{
		controller.addCar(buildCarRequest(SEDAN));
		controller.addCar(buildCarRequest(SEDAN));
		controller.addCar(buildCarRequest(SEDAN));
		addReservationForTomorrow(SEDAN, 3);

		assertThat(controller.getAvailableCars(SEDAN, NOW, 3)).hasSize(2);
		assertThat(controller.getAvailableCars(SEDAN, TOMORROW.plus(3, ChronoUnit.DAYS), 3)).hasSize(3);
	}

	@Test
	void testGetAvailableCarsWhenNoSuchCarTypeAvailable()
	{
		controller.addCar(buildCarRequest(SEDAN));

		assertThat(controller.getAvailableCars(SUV, NOW, 1)).isEmpty();
	}

	@Test
	void testGetAvailableCarsWhenCarStatusNotAvailable()
	{
		var carRequest = buildCarRequest(SEDAN);
		carRequest.setStatus(CarStatus.RETIRED);
		controller.addCar(carRequest);

		assertThat(controller.getAvailableCars(SEDAN, NOW, 1)).isEmpty();
	}

	@Test
	void testGetAvailableCarsReservationDoesNotAffectOtherCarTypes()
	{
		controller.addCar(buildCarRequest(SEDAN));
		controller.addCar(buildCarRequest(VAN));
		addOneDaySedanReservation();

		assertThat(controller.getAvailableCars(VAN, TOMORROW, 1)).hasSize(1);
	}

	@ParameterizedTest
	@MethodSource("intervalsAvailable")
	void testGetAvailableCarsOverlappingPeriods(Instant startDate, Integer numberOfDays, boolean carAvailable)
	{
		controller.addCar(buildCarRequest(SEDAN));
		addOneDaySedanReservation();

		assertThat(!controller.getAvailableCars(SEDAN, startDate, numberOfDays).isEmpty()).isEqualTo(carAvailable);
	}

	private void addOneDaySedanReservation()
	{
		reservationController.createReservation(CreateReservationRequest.builder()
				.carType(SEDAN)
				.startTime(TOMORROW)
				.numberOfDays(1)
				.customerName(CUSTOMER_NAME)
				.build());
	}

	private void addReservationForTomorrow(CarType carType, Integer numberOfDays)
	{
		reservationController.createReservation(CreateReservationRequest.builder()
				.carType(carType)
				.startTime(TOMORROW)
				.numberOfDays(numberOfDays)
				.customerName(CUSTOMER_NAME)
				.build());
	}

	private AddCarRequest buildCarRequest(CarType type)
	{
		return AddCarRequest.builder()
				.type(type)
				.status(CarStatus.AVAILABLE)
				.basePrice(BigDecimal.valueOf(100))
				.plateNumber(RandomStringUtils.secure().nextAlphanumeric(5))
				.build();
	}
}