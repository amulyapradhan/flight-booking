package com.flightResrvation.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.flightResrvation.entity.Reservation;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

}
