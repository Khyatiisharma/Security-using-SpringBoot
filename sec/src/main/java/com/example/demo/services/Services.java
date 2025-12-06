package com.example.demo.services;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.UserDetailsdto;
import com.example.demo.exception.UserNotFoundException;
import com.example.demo.repository.Repository;
import com.example.demo.user.User;
@Service
public class Services {
	@Autowired
	Repository u;
	
	
	public User createUser( User user) {
		return u.save(user);
	}
	public  List<User> getall() {
		return u.findAll();
	}
	public UserDetailsdto userbyid(int id) {
		 User u1  = u.findById(id).orElseThrow(() -> new UserNotFoundException ("user not ")); 
		 UserDetailsdto u2 = new UserDetailsdto();
		 u2.setName(u1.getName());
		 return u2;
		
	}             
	
	public String deleteuser(int id) {
		u.deleteById(id);
		return "Deleted Successfull";
	}
	
	public User updateUser(int id ,User n) {
		User existing = u.findById(id).orElseThrow();
		existing.setName(n.getName());
		existing.setAge(n.getAge());
		existing.setPhonenumber(n.getPhonenumber());
       
		u.save(existing);
		return existing;
	}
	public User findbyP(String phonenumber) {
		return u.findByPhonenumber(phonenumber);
	}
	
	
	

}
