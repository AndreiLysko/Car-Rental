package com.crd.lysko.rental.model.response;

import lombok.Builder;

import java.time.Instant;

@Builder
public class ReservationDetailsResponse
{

	private Long id;
	private Long carId;
	private Instant startTime;
	private Instant endTime;
	private String customerName;
	private String additionalDetails;
}
