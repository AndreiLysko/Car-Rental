package com.crd.lysko.rental.service.impl;

import com.crd.lysko.rental.exception.CarNotFoundException;
import com.crd.lysko.rental.repository.CarsRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static com.crd.lysko.rental.model.CarType.SEDAN;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CarServiceImplTest
{
	@Mock
	private CarsRepository carsRepository;

	@InjectMocks
	private CarServiceImpl service;

	@Test
	void testGetByPlateNumberWhenPlateNotFound()
	{
		when(carsRepository.getCarByPlateNumber(SEDAN, "12345")).thenReturn(null);
		Assertions.assertThrows(CarNotFoundException.class, () -> service.getCarByLicensePlate(SEDAN, "12345"));
	}
}