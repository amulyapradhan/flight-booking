package com.flightResrvation.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.flightResrvation.entity.Passenger;

public interface PassengerRepository extends JpaRepository<Passenger, Long> {

}
