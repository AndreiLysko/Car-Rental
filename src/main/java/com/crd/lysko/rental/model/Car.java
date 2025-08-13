package com.crd.lysko.rental.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@Entity
@Table(name = "cars")
@NoArgsConstructor
@AllArgsConstructor
public class Car
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(nullable = false)
	@Enumerated(EnumType.STRING)
	private CarType type;
	@Column(nullable = false)
	@Enumerated(EnumType.STRING)
	private CarStatus status;
	@Column(nullable = false)
	private BigDecimal basePrice;
	@Column(nullable = false, unique = true)
	private String plateNumber;
	private String notes;
	// ... whatever fields we need for a car i.e., age, model, transmission
}
