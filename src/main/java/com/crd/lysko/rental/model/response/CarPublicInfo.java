package com.crd.lysko.rental.model.response;

import com.crd.lysko.rental.model.CarType;
import lombok.Builder;

import java.math.BigDecimal;

@Builder
public class CarPublicInfo
{

	private Long id;
	private CarType type;
	private BigDecimal totalPrice;
}
