package com.crd.lysko.rental.model.response;

import com.crd.lysko.rental.model.CarStatus;
import com.crd.lysko.rental.model.CarType;
import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;

@Getter
@Builder
public class CarAdminInfo
{
	private Long id;
	private CarType type;
	private CarStatus status;
	private BigDecimal basePrice;
	private String plateNumber;
	private String notes;
}
