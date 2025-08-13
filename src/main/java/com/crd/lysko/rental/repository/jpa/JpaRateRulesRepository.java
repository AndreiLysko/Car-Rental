package com.crd.lysko.rental.repository.jpa;

import com.crd.lysko.rental.model.RateRule;
import org.springframework.context.annotation.Profile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;

@Repository
@Profile({"dev", "prod"})
public interface JpaRateRulesRepository
		extends JpaRepository<RateRule, Long>
{

	@Query("SELECT r FROM RateRule r WHERE r.effectiveFrom <= ?1 AND (r.effectiveTo IS NULL OR r.effectiveTo > ?1)")
	List<RateRule> findAllActiveAt(Instant rentalStartDate);
}
