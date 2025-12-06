package com.example.demo;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.forwardedUrl;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import com.example.demo.repository.Repository;
import com.example.demo.user.User;

@SpringBootTest
class Demo11ApplicationTests {
@Autowired 
Repository r;



	@Test
	void contextLoads() {
		
		
		
		
		Page<User> p= r.findfew(PageRequest.of(1, 3));
		for(User u:p) {
			System.out.println(u.getName());
		}
	}

}
