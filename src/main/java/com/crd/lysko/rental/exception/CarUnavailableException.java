package com.crd.lysko.rental.exception;

import com.crd.lysko.rental.model.CarType;

import java.io.Serial;

public class CarUnavailableException
		extends RuntimeException
{
	@Serial
	private static final long serialVersionUID = 1071364146110305235L;

	private static final String MESSAGE_PATTERN = "No car of type %s is available";

	public CarUnavailableException(CarType carType)
	{
		super(MESSAGE_PATTERN.formatted(carType));
	}
}
