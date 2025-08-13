package com.crd.lysko.rental.repository;

import com.crd.lysko.rental.model.CarType;
import com.crd.lysko.rental.model.Reservation;

import java.time.Instant;
import java.util.List;

public interface ReservationsRepository
{
	Reservation save(Reservation reservation);

	Reservation getById(Long id);

	List<Reservation> getOverlappingReservations(CarType carType, Instant startDate, Instant endDate);

	void deleteById(Long id);

	void deleteAll();
}
