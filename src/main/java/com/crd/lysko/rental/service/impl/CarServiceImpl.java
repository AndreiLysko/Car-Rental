package com.crd.lysko.rental.service.impl;

import com.crd.lysko.rental.exception.CarNotFoundException;
import com.crd.lysko.rental.model.Car;
import com.crd.lysko.rental.model.CarType;
import com.crd.lysko.rental.repository.CarsRepository;
import com.crd.lysko.rental.service.CarService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CarServiceImpl
		implements CarService
{
	private final CarsRepository repository;

	@Override
	public List<Car> getAvailableCars(CarType type)
	{
		return repository.getAvailableCars(type);
	}

	@Override
	public Car getCarByLicensePlate(CarType type, String licensePlate)
	{
		return Optional.ofNullable(repository.getCarByPlateNumber(type, licensePlate))
				.orElseThrow(() -> new CarNotFoundException(licensePlate));
	}

	@Override
	public Car addCar(Car car)
	{
		return repository.save(car);
	}

	@Override
	public Car updateCar(Car car)
	{
		// TODO: verify car exists
		return repository.save(car);
	}

	@Override
	public void deleteCar(CarType type, Long id)
	{
		repository.deleteById(type, id);
	}
}
