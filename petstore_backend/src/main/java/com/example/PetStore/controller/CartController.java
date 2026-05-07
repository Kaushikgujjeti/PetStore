package com.example.PetStore.controller;

import com.example.PetStore.entity.Cart;
import com.example.PetStore.service.CartService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cart")
@CrossOrigin(origins = "*")
public class CartController {

    @Autowired
    private CartService cartService;

    // add item
    @PostMapping("/add")
    public Cart addItem(@RequestBody Cart cart) {
        return cartService.addCartItem(cart);
    } 
    
    @PostMapping("/add/{id}/{petid}")
    public Cart addToCart(@PathVariable Integer petid,@PathVariable Integer id, @RequestParam(defaultValue = "1") Integer quantity) {
        return cartService.addToCart(petid,id,quantity);
    }

    //  get item by id  
    @GetMapping("/{id}") 
    public Cart getCartItem(@PathVariable Long id) { 
        return cartService.getCartItemById(id);
    }

    //  fetch all 
    @GetMapping("/all")
    public List<Cart> getAllCartItems() {
        return cartService.getAllCartItems();
        
    }

    // get cart by user
    @GetMapping("/user/{userId}")
    public List<Cart> getCartByUser(@PathVariable Long userId) {
        return cartService.getCartByUser(userId); 
    }

    //  update byId
    @PutMapping("/update/{id}") 
    public Cart updateCart(@PathVariable Long id, @RequestBody Cart cart) {
        return cartService.updateCartById(id, cart); 
    }  

    //  delete by id
    @DeleteMapping("/delete/{userid}/{id}")
    public String deleteCart(@PathVariable Long userid,
                             @PathVariable Long id) {

        cartService.deleteCartByUserAndId(userid, id);
        return "Deleted"; 
    }

    //  delete all items
    @DeleteMapping("/clear/{userId}")
    public String clearCart(@PathVariable Long userId) {
        cartService.clearCart(userId);
        return "Cart cleared";                                     
    }
    
}