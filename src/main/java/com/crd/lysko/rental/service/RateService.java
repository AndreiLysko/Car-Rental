package com.crd.lysko.rental.service;

import com.crd.lysko.rental.model.Car;
import com.crd.lysko.rental.model.RateRule;
import com.crd.lysko.rental.model.response.CarPublicInfo;

import java.time.Instant;
import java.util.List;

public interface RateService
{
	CarPublicInfo getCarTotalPrice(Car car, Instant startDate, Integer numberOfDays);

	List<CarPublicInfo> getAvailableCarsWithTotalPrice(List<Car> cars, Instant startDate, Integer numberOfDays);

	void addRule(RateRule rule);
}
