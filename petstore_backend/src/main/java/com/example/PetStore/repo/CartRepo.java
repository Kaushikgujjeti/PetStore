package com.example.PetStore.repo;

import com.example.PetStore.entity.Cart;
import com.example.PetStore.entity.User;
import com.example.PetStore.entity.PetStore;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CartRepo extends JpaRepository<Cart, Long> {

    // get all cart items of a user
    List<Cart> findByUserId(Long userId);

    // used in addToCart service
    Cart findByUserAndPet(User user, PetStore pet);

    // delete specific cart item of a user 
    void deleteByIdAndUserId(Long id, Long userId);

	void deleteByUserAndId(Long id, Long userId);
}