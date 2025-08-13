package com.crd.lysko.rental.repository.dummy;

import com.crd.lysko.rental.model.Car;
import com.crd.lysko.rental.model.CarStatus;
import com.crd.lysko.rental.model.CarType;
import com.crd.lysko.rental.repository.CarsRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Slf4j
@Repository
@Profile({"local", "test"})
public class DummyCarsRepository
		implements CarsRepository
{
	private final AtomicLong idSequence = new AtomicLong(1);
	private final Map<Long, Car> cars = new ConcurrentHashMap<>();

	@Override
	public Car save(Car car)
	{
		// Imitate DB auto id increment
		if (car.getId() == null)
		{
			car.setId(idSequence.getAndIncrement());
		}
		cars.put(car.getId(), car);
		return car;
	}

	@Override
	public Car getById(Long id)
	{
		return cars.get(id);
	}

	@Override
	public void deleteById(CarType type, Long id)
	{
	}

	@Override
	public Car getCarByPlateNumber(CarType type, String plateNumber)
	{
		// Emulate DB index
		return cars.values().stream()
				.filter(car -> car.getPlateNumber().equals(plateNumber))
				.findFirst().orElse(null);
	}

	@Override
	public List<Car> getAvailableCars(CarType type)
	{
		// Emulate DB index
		return cars.values().stream()
				.filter(car -> car.getType() == type)
				.filter(car -> car.getStatus() == CarStatus.AVAILABLE)
				.toList();
	}

	@Override
	public void deleteAll()
	{
		cars.clear();
		idSequence.set(1);
	}
}
