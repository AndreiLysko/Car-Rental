package com.crd.lysko.rental.repository.dummy;

import com.crd.lysko.rental.model.RateRule;
import com.crd.lysko.rental.repository.RateRulesRepository;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Repository
@Profile({"local", "test"})
public class DummyRateRulesRepository
		implements RateRulesRepository
{
	private List<RateRule> rules = new CopyOnWriteArrayList<>();

	@Override
	public RateRule save(RateRule rateRule)
	{
		return null;
	}

	@Override
	public List<RateRule> getEffectiveRules(Instant date)
	{
		return List.of();
	}
}
