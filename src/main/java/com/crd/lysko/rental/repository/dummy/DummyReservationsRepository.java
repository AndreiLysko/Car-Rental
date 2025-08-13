package com.crd.lysko.rental.repository.dummy;

import com.crd.lysko.rental.exception.ReservationConflictException;
import com.crd.lysko.rental.model.CarType;
import com.crd.lysko.rental.model.Reservation;
import com.crd.lysko.rental.model.ReservationStatus;
import com.crd.lysko.rental.repository.ReservationsRepository;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
@Profile({"local", "test"})
public class DummyReservationsRepository
		implements ReservationsRepository
{
	private final AtomicLong idSequence = new AtomicLong(1);
	private final Map<Long, Reservation> reservations = new ConcurrentHashMap<>();
	private final Map<Long, List<Reservation>> reservationsByCar = new ConcurrentHashMap<>();

	@Override
	public Reservation save(Reservation reservation)
	{
 		if (reservation.getId() == null) // New reservation
		{
			// Emulate DB constraints and indexes
			var overlapExists = reservationsByCar.getOrDefault(reservation.getCar().getId(), List.of())
					.stream()
					.filter(r -> r.getStatus().equals(ReservationStatus.CONFIRMED))
					.anyMatch(r -> reservation.getStartTime().isBefore(r.getEndTime())
							&& reservation.getEndTime().isAfter(r.getStartTime()));
			if (overlapExists)
			{
				throw new ReservationConflictException(reservation.getCar().getId(), reservation.getStartTime(), reservation.getEndTime());
			}
			reservation.setId(idSequence.getAndIncrement());
		}

		reservations.put(reservation.getId(), reservation);
		reservationsByCar.computeIfAbsent(reservation.getCar().getId(),_ ->  new ArrayList<>()).add(reservation);
		return reservation;
	}

	@Override
	public Reservation getById(Long id)
	{
		return reservations.get(id);
	}

	@Override
	public List<Reservation> getOverlappingReservations(CarType carType, Instant startDate, Instant endDate)
	{
		return reservations.values().stream()
				.filter(reservation -> reservation.getCar().getType().equals(carType))
				.filter(reservation -> reservation.getStartTime().isBefore(endDate))
				.filter(reservation -> reservation.getEndTime().isAfter(startDate))
				.toList();
	}

	@Override
	public void deleteById(Long id)
	{
		reservations.remove(id);
	}

	@Override
	public void deleteAll()
	{
		reservations.clear();
		idSequence.set(1);
	}
}
