package com.example.demo.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.UserDetailsdto;
import com.example.demo.services.Services;
import com.example.demo.user.User;
@RestController
@RequestMapping("/api")
public class Controller {
	@Autowired
  Services s;
	
	@PostMapping("/user")
	public User create(@RequestBody User user) {
		return s.createUser(user);
	}
  
	@GetMapping("/user")
	public List<User> getAll(){
		return s.getall();
	}
	
	@GetMapping("/user/{id}")
	public UserDetailsdto userByid(@PathVariable int id) {
		return s.userbyid(id);
	}
	
	@DeleteMapping("/user/{id}")
	public String delete(@PathVariable int id) {
		s.deleteuser(id);
		return "Deleted";
	}
	@PutMapping("/user/{id}")
	public User update(@PathVariable int id, @RequestBody User newu) {
		return s.updateUser(id, newu);
	}
	@GetMapping("/user/ph/{phonenumber}")
	public User findByp(@PathVariable String phonenumber) {
		return s.findbyP(phonenumber);
	}
}
