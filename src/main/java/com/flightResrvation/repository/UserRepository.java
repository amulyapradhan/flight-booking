package com.flightResrvation.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.flightResrvation.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

	User findByEmail(String emailId);

}
