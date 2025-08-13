package com.crd.lysko.rental.service.impl;

import com.crd.lysko.rental.model.CarType;
import com.crd.lysko.rental.model.Reservation;
import com.crd.lysko.rental.model.ReservationStatus;
import com.crd.lysko.rental.repository.CarsRepository;
import com.crd.lysko.rental.repository.ReservationsRepository;
import com.crd.lysko.rental.service.ReservationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservationServiceImpl
		implements ReservationService
{
	private final ReservationsRepository repository;
	private final CarsRepository carsRepository;

	@Override
	public Reservation addReservation(Long carId, Instant startDate, Integer numberOfDays, String customerName)
	{
		return repository.save(Reservation.builder()
				.car(carsRepository.getById(carId))
				.status(ReservationStatus.CONFIRMED)
				.startTime(startDate)
				.endTime(startDate.plus(numberOfDays, ChronoUnit.DAYS))
				.customerName(customerName)
				.build());
	}

	@Override
	public Reservation updateReservation(Reservation reservation)
	{
		return repository.save(reservation);
	}

	@Override
	public Reservation getReservationById(Long id)
	{
		return repository.getById(id);
	}

	@Override
	public List<Reservation> getReservations(CarType type, Instant startDate, Instant endDate)
	{
		return repository.getOverlappingReservations(type, startDate, endDate);
	}

	@Override
	public void deleteReservation(Long id)
	{
		repository.deleteById(id);
	}
}
