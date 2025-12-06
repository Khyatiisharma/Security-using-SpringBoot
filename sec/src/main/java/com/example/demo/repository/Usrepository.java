package com.example.demo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.user.*;

public interface Usrepository extends JpaRepository<Us,Long>{

	Optional<Us> findByUsername(String name);
	
	
}
