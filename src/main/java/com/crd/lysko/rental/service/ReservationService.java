package com.crd.lysko.rental.service;

import com.crd.lysko.rental.model.CarType;
import com.crd.lysko.rental.model.Reservation;

import java.time.Instant;
import java.util.List;

public interface ReservationService
{
	Reservation addReservation(Long carId, Instant startDate, Integer numberOfDays, String customerName);

	Reservation updateReservation(Reservation reservation);

	Reservation getReservationById(Long id);

	List<Reservation> getReservations(CarType type, Instant startDate, Instant endDate);

	void deleteReservation(Long id);
}
