package com.practice.spring.mydiaryrestapi.services;

import java.util.List;

import com.practice.spring.mydiaryrestapi.entities.User;

public interface UserService {
	public User save(User user);
	public User update(User user);
	public void delete(User user);
	public User findById(Long id);
	public List<User> findAll();
	public User findByUsername(String username);
}
