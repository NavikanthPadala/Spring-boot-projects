package com.practice.jwt.controller;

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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.practice.jwt.business.UserService;
import com.practice.jwt.entities.Users;
import com.practice.jwt.model.UserLogin;
import com.practice.jwt.model.UsersJwtImpl;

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
	public List<Users> findALlUserss(@RequestParam("token") String token){
		boolean valid=false;
		UsersJwtImpl uji= new UsersJwtImpl();
		valid=uji.isTokenValid(token);
		List<Users> users=null;
		if(valid==true) {
		users=userService.findAll();
		System.out.println("token is valid, users list displayed");
		}
		else {
			users=null;
			System.out.println("token is invalid, users list will not be displayed");
		}
		return users;
	}
	
	@GetMapping("/{id}")
	public Users findUsers(@PathVariable("id") long id) {
		Users user=userService.findById(id);
		return user;
	}
	
	@PostMapping("/")
	public Users insertUsers(@RequestBody Users user) {
		Users savedUsers=userService.save(user);
		return savedUsers;
	}
	
	@DeleteMapping("/{id}")
	public void deleteUsers(@PathVariable("id") long id) {
		Users user=userService.findById(id);
		userService.delete(user);
	}
	
	@PutMapping("/")
	public Users updateUsers(@RequestBody Users user) {
		Users updatedUsers=userService.update(user);
		return updatedUsers;
	}
	
	@PutMapping("/{id}")
	public Users updateUsers2(@PathVariable("id") long id,@RequestBody Users user) {
		Users user1= userService.findById(id);
		user1.setPassword(user.getPassword());
		user1.setUsername(user.getUsername());
		Users updatedUsers=userService.update(user1);
		return updatedUsers;
	}
	
	@PatchMapping("/{id}")
	public Users patchUsers(@PathVariable("id") long id,@RequestBody Users user) {
		Users user1= userService.findById(id);
		String password=user.getPassword();
		String username=user.getUsername();
		
		if(password!=null && password.length()>0) {
			user1.setPassword(password);
		}
		if(username!=null && username.length()>0) {
			user1.setUsername(username);
		}
		Users updatedUsers=userService.update(user1);
		return updatedUsers;
	}
	
	@PostMapping("/login")
	public String userToken(@RequestBody UserLogin user) {
		
		String token="";
		
		UsersJwtImpl uji= new UsersJwtImpl();
		
		token=uji.getUserToken(user);
		System.out.println(token);
		return token;
	}
	
}
