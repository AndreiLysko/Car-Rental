package com.crd.lysko.rental.repository;

import com.crd.lysko.rental.model.RateRule;

import java.time.Instant;
import java.util.List;

public interface RateRulesRepository
{

	RateRule save(RateRule rateRule);

	List<RateRule> getEffectiveRules(Instant date);
}
