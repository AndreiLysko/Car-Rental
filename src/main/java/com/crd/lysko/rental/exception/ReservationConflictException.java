package com.crd.lysko.rental.exception;

import java.io.Serial;
import java.time.Instant;

public class ReservationConflictException
		extends RuntimeException
{
	@Serial
	private static final long serialVersionUID = -4742695709637123644L;

	private static final String MESSAGE_PATTERN = "Reservation for car %s already exists for dates %s-%s";

	public ReservationConflictException(Long carId, Instant startDate, Instant endDate)
	{
		super(MESSAGE_PATTERN.formatted(carId, startDate, endDate));
	}
}
