package com.practice.spring.mydiaryrestapi.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.practice.spring.mydiaryrestapi.entities.User;
import com.practice.spring.mydiaryrestapi.repositories.UserRepository;

@Service
public class UserServiceImpl implements UserService {
	@Autowired
	private UserRepository userRepository;
	
	
	public UserRepository getUserRepository() {
		return userRepository;
	}

	public void setUserRepository(UserRepository userRepository) {
		this.userRepository = userRepository;
	}

	@Override
	public User save(User User) {
	
		return userRepository.save(User);
	}
	@Override
	public User update(User User) {
	
		return userRepository.save(User);
	}

	@Override
	public void delete(User User) {
		userRepository.delete(User);
		
	}

	@Override
	public User findById(Long id) {
		return userRepository.findById(id).get();
	}

	@Override
	public List<User> findAll() {
		return userRepository.findAll();
	}

	@Override
	public User findByUsername(String username) {
		return userRepository.findByUsername(username);
	}
}
