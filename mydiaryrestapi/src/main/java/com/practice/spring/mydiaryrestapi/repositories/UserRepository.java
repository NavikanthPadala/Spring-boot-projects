package com.practice.spring.mydiaryrestapi.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.practice.spring.mydiaryrestapi.entities.User;

public interface UserRepository extends JpaRepository<User, Long> {
	public User findByUsername(String username);
}
