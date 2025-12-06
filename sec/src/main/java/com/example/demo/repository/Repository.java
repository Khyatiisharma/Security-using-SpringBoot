package com.example.demo.repository;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.demo.user.User;

public interface Repository extends JpaRepository<User,Integer>{
   User findByPhonenumber(String phonenumber);
   
   @Query(value="Select * from users",nativeQuery=true)
   Page<User> findfew(Pageable pageable);
}
