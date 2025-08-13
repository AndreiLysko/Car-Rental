package com.crd.lysko.rental.repository.jpa;

import com.crd.lysko.rental.model.Car;
import com.crd.lysko.rental.repository.CarsRepository;
import org.springframework.context.annotation.Profile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
@Profile({"dev", "prod"})
public interface JpaCarsRepository
		extends CarsRepository, JpaRepository<Car, Long>
{

}
