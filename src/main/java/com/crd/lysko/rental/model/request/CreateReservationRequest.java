package com.crd.lysko.rental.model.request;

import com.crd.lysko.rental.model.CarType;
import lombok.Builder;
import lombok.Getter;

import java.time.Instant;

@Getter
@Builder
public class CreateReservationRequest
{
	private CarType carType;
	private Instant startTime;
	private Integer numberOfDays;
	private String customerName;
	private String additionalDetails;
}
