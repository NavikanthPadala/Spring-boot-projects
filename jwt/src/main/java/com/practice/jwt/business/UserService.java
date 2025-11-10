package com.practice.jwt.business;

import java.util.List;

import com.practice.jwt.entities.Users;


public interface UserService {
	public Users save(Users user);
	public Users update(Users user);
	public void delete(Users user);
	public Users findById(Long id);
	public List<Users> findAll();
	public Users findByUsersname(String username);
}
