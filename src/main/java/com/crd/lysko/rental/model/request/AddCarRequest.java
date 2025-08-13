package com.crd.lysko.rental.model.request;

import com.crd.lysko.rental.model.CarStatus;
import com.crd.lysko.rental.model.CarType;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Builder
public class AddCarRequest
{
	private CarType type;
	private CarStatus status;
	private BigDecimal basePrice;
	private String plateNumber;
	private String notes;
}
