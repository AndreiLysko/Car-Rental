package com.crd.lysko.rental.repository.jpa;

import com.crd.lysko.rental.model.Reservation;
import org.springframework.context.annotation.Profile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
@Profile({"dev", "prod"})
public interface JpaReservationsRepository
		extends JpaRepository<Reservation, Long>
{

}
