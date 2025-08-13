package com.crd.lysko.rental.service.impl;

import com.crd.lysko.rental.model.Car;
import com.crd.lysko.rental.model.RateRule;
import com.crd.lysko.rental.model.response.CarPublicInfo;
import com.crd.lysko.rental.repository.RateRulesRepository;
import com.crd.lysko.rental.service.RateService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RateServiceImpl
		implements RateService
{

	private final RateRulesRepository repository;

	@Override
	public CarPublicInfo getCarTotalPrice(Car car, Instant startDate, Integer numberOfDays)
	{
		return applyRateRules(car, numberOfDays, repository.getEffectiveRules(startDate));
	}

	@Override
	public List<CarPublicInfo> getAvailableCarsWithTotalPrice(List<Car> cars, Instant startDate, Integer numberOfDays)
	{
		var rules = repository.getEffectiveRules(startDate);
		return cars.stream().map(car -> applyRateRules(car, numberOfDays, rules)).toList();
	}

	@Override
	public void addRule(RateRule rule)
	{
		repository.save(rule);
	}

	private CarPublicInfo applyRateRules(Car car, Integer numberOfDays, List<RateRule> rules)
	{
		return CarPublicInfo.builder()
				.id(car.getId())
				.totalPrice(getTotalCost(rules, car, numberOfDays))
				.type(car.getType())
				.build();
	}

	private BigDecimal getTotalCost(List<RateRule> rules, Car car, Integer numberOfDays)
	{
		// Some logic for effective rule selection
		// For dummy impl >= 3 days, price 75% a day
		var dailyRate = numberOfDays >= 3
				? car.getBasePrice().multiply(new BigDecimal("0.75"))
				: car.getBasePrice();

		return dailyRate.multiply(new BigDecimal(numberOfDays));
	}
}
