package com.example.PetStore.service;

import com.example.PetStore.entity.Cart;
import com.example.PetStore.entity.PetStore;
import com.example.PetStore.entity.User;
import com.example.PetStore.repo.CartRepo;
import com.example.PetStore.repo.PetStoreRepo;
import com.example.PetStore.repo.UserRepo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartService {

    @Autowired
    private CartRepo cartRepo;
    

@Autowired
private UserRepo ur;

@Autowired
private PetStoreRepo pr;

    public Cart getCartItemById(Long id) {
        return cartRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Cart not found"));
    }

    public List<Cart> getCartByUser(Long userId) {
        return cartRepo.findByUserId(userId);
    }

    public Cart updateCartById(Long id, Cart updatedCart) {
        Cart cart = getCartItemById(id);
        cart.setQuantity(updatedCart.getQuantity());
        return cartRepo.save(cart);
    }
    
    
   
 // delete cart by id
    public void deleteCartByUserAndId(Long userId, Long id) {
        cartRepo.deleteByUserAndId(id, userId);
    }
    
    
    //clear cart
    public void clearCart(Long userId) {
        cartRepo.deleteById(userId);
    }
    //add to cart
    public Cart addCartItem(Cart cart) {
        return cartRepo.save(cart);
    }
    //get all
    public List<Cart> getAllCartItems() {
        return cartRepo.findAll(); 
    }

	//add to cart service
    public Cart addToCart(Integer petid, Integer userid, Integer quantity) {

        User user = ur.findById(userid)
                .orElseThrow(() -> new RuntimeException("User not found"));

        PetStore pet = pr.findById(petid)
                .orElseThrow(() -> new RuntimeException("Pet not found"));

        Cart existingCart = cartRepo.findByUserAndPet(user, pet);

        if (existingCart != null) {
            existingCart.setQuantity(existingCart.getQuantity() + quantity);
            return cartRepo.save(existingCart);
        }

        Cart newItem = new Cart();
        newItem.setUser(user);
        newItem.setPet(pet);
        newItem.setQuantity(quantity);

        return cartRepo.save(newItem);  
    }
		
	} 
