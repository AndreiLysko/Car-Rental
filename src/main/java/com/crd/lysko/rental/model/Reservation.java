package com.crd.lysko.rental.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@Builder
@Entity
@Table(name = "reservations")
@NoArgsConstructor
@AllArgsConstructor
public class Reservation
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(nullable = false)
	private ReservationStatus status;
	@ManyToOne(optional = false)
	@JoinColumn(name = "car_id")
	private Car car;
	@Column(nullable = false)
	private Instant startTime;
	@Column(nullable = false)
	private Instant endTime;
	@Column(nullable = false)
	private String customerName;
	private String additionalDetails;
	// Leaving unstructured field for any additional data i.e., driver license, age whatever
}
