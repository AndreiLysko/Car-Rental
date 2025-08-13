package com.crd.lysko.rental.service;

import com.crd.lysko.rental.model.Car;
import com.crd.lysko.rental.model.CarType;

import java.util.List;

public interface CarService
{
	List<Car> getAvailableCars(CarType carType);

	Car getCarByLicensePlate(CarType type, String licensePlate);

	Car addCar(Car car);

	Car updateCar(Car car);

	// Artificially add a car type for dummy implementation
	void deleteCar(CarType type, Long id);
}
