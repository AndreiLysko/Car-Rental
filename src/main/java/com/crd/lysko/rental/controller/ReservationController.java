package com.crd.lysko.rental.controller;

import com.crd.lysko.rental.exception.CarUnavailableException;
import com.crd.lysko.rental.model.request.CreateReservationRequest;
import com.crd.lysko.rental.model.response.CreateReservationResponse;
import com.crd.lysko.rental.model.response.ReservationDetailsResponse;
import com.crd.lysko.rental.service.CarService;
import com.crd.lysko.rental.service.ReservationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/reservations")
@RequiredArgsConstructor
public class ReservationController
{
	private final CarService carService;
	private final ReservationService reservationService;

	@PostMapping
	public CreateReservationResponse createReservation(CreateReservationRequest request)
	{
		var carType = request.getCarType();
		var startDate = request.getStartTime();
		var numberOfDays = request.getNumberOfDays();

		var availableCars = carService.getAvailableCars(carType);
		if (availableCars.isEmpty())
		{
			throw new CarUnavailableException(carType);
		}

		var reservation = reservationService.addReservation(availableCars.getFirst().getId(), startDate, numberOfDays, request.getCustomerName());
		return new CreateReservationResponse(reservation.getId());
	}

	@GetMapping("/{id}")
	public ReservationDetailsResponse getReservationDetails(@PathVariable Long id)
	{
		var reservation = reservationService.getReservationById(id);
		return ReservationDetailsResponse.builder()
				.id(id)
				.carId(reservation.getCar().getId())
				.startTime(reservation.getStartTime())
				.endTime(reservation.getEndTime())
				.customerName(reservation.getCustomerName())
				.additionalDetails(reservation.getAdditionalDetails()).build();
	}

	// Other endpoints to cancel or update reservation details
}
