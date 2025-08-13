package com.crd.lysko.rental.exception;

import java.io.Serial;

public class CarNotFoundException
		extends RuntimeException
{
	@Serial
	private static final long serialVersionUID = -1949237256158062720L;
	private static final String MESSAGE_PATTERN = "Car with plate %s not found";

	public CarNotFoundException(String plateNumber)
	{
		super(MESSAGE_PATTERN.formatted(plateNumber));
	}
}
