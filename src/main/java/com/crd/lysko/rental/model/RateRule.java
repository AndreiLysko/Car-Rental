package com.crd.lysko.rental.model;

import java.math.BigDecimal;
import java.time.Instant;

public class RateRule
{

	private Long id;
	private Instant effectiveFrom;
	private Instant effectiveTo;
	private BigDecimal rateMultiplier;
	// Any other fields that might affect rates (car type, number of days, etc.)
}
