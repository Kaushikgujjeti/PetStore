package com.example.PetStore.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.PetStore.entity.User;

@Repository
public interface UserRepo extends JpaRepository<User, Integer>{ 
	
	User findByEmailAndPassword(String email, String password);
	
	Optional<User> findByEmail(String email);

}
