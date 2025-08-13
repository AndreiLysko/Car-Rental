package com.crd.lysko.rental.controller;

import com.crd.lysko.rental.model.Car;
import com.crd.lysko.rental.model.CarType;
import com.crd.lysko.rental.model.request.AddCarRequest;
import com.crd.lysko.rental.model.response.CarAdminInfo;
import com.crd.lysko.rental.model.response.CarPublicInfo;
import com.crd.lysko.rental.service.CarService;
import com.crd.lysko.rental.service.RateService;
import com.crd.lysko.rental.service.ReservationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;

@RestController
@RequestMapping("/api/v1/cars")
@RequiredArgsConstructor
public class CarController
{

	private final CarService carService;
	private final ReservationService reservationService;
	private final RateService rateService;

	// TODO: add pagination, validations etc.
	@GetMapping(value = "/available")
	public List<CarPublicInfo> getAvailableCars(CarType carType, Instant startDate, Integer numberOfDays)
	{
		var reservations = reservationService.getReservations(carType, startDate, startDate.plus(numberOfDays, ChronoUnit.DAYS));
		var cars = carService.getAvailableCars(carType).stream()
				.skip(reservations.size())
				.toList();
		return rateService.getAvailableCarsWithTotalPrice(cars, startDate, numberOfDays);
	}

	@PostMapping
	public CarAdminInfo addCar(AddCarRequest request)
	{
		var car = carService.addCar(Car.builder()
				.type(request.getType())
				.status(request.getStatus())
				.plateNumber(request.getPlateNumber())
				.basePrice(request.getBasePrice())
				.notes(request.getNotes()).build());

		return CarAdminInfo.builder()
				.id(car.getId())
				.basePrice(car.getBasePrice())
				.type(car.getType())
				.plateNumber(car.getPlateNumber())
				.status(car.getStatus())
				.notes(car.getNotes())
				.build();
	}

	// Other endpoints necessary for car maintenance and details update (mileage, condition, etc.)
}
