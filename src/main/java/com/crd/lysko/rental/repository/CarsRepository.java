package com.crd.lysko.rental.repository;

import com.crd.lysko.rental.model.Car;
import com.crd.lysko.rental.model.CarType;

import java.util.List;

public interface CarsRepository
{

	Car save(Car car);

	Car getById(Long id);

	void deleteById(CarType type, Long id);

	Car getCarByPlateNumber(CarType type, String plateNumber);

	List<Car> getAvailableCars(CarType type);

	void deleteAll();
}
