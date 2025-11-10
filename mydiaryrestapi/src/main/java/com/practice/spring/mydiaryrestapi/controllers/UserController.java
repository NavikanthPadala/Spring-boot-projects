package com.practice.spring.mydiaryrestapi.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.practice.spring.mydiaryrestapi.entities.User;
import com.practice.spring.mydiaryrestapi.services.UserService;

@RestController
@RequestMapping("/users")
public class UserController {
	@Autowired
	private UserService userService;

	public UserService getUserService() {
		return userService;
	}

	public void setUserService(UserService userService) {
		this.userService = userService;
	}
	
	@GetMapping("/")
	public List<User> findALlUsers(){
		List<User> users=userService.findAll();
		return users;
	}
	
	@GetMapping("/{id}")
	public User findUser(@PathVariable("id") long id) {
		User user=userService.findById(id);
		return user;
	}
	
	@PostMapping("/")
	public User insertUser(@RequestBody User user) {
		User savedUser=userService.save(user);
		return savedUser;
	}
	
	@DeleteMapping("/{id}")
	public void deleteUser(@PathVariable("id") long id) {
		User user=userService.findById(id);
		userService.delete(user);
	}
	
	@PutMapping("/")
	public User updateUser(@RequestBody User user) {
		User updatedUser=userService.update(user);
		return updatedUser;
	}
	
	@PutMapping("/{id}")
	public User updateUser2(@PathVariable("id") long id,@RequestBody User user) {
		User user1= userService.findById(id);
		user1.setPassword(user.getPassword());
		user1.setUsername(user.getUsername());
		User updatedUser=userService.update(user1);
		return updatedUser;
	}
	
	@PatchMapping("/{id}")
	public User patchUser(@PathVariable("id") long id,@RequestBody User user) {
		User user1= userService.findById(id);
		String password=user.getPassword();
		String username=user.getUsername();
		
		if(password!=null && password.length()>0) {
			user1.setPassword(password);
		}
		if(username!=null && username.length()>0) {
			user1.setUsername(username);
		}
		User updatedUser=userService.update(user1);
		return updatedUser;
	}
	
}
