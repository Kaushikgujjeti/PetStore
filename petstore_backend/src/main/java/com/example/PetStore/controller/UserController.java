package com.example.PetStore.controller;

import java.util.List;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.PetStore.entity.PetStore;
import com.example.PetStore.entity.User;
import com.example.PetStore.service.OtpService;
import com.example.PetStore.service.UserService;
import java.util.Map;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService us;
    
    @Autowired
    private OtpService otp;
 
    @PostMapping("/addUser")
    public User addUser(@RequestBody User user) {
    	user.setRole("User");
        return us.addUser(user);
    }

    @PostMapping("/addall")
    public List<User> addAll(@RequestBody List<User> users) {
        return us.addAll(users);
    }

    @GetMapping("/getall")
    public List<User> fetchAll() {
        return us.fetchAll();
    }

    @GetMapping("/getBy/{id}")
    public User findById(@PathVariable Integer id) {
        return us.findById(id); 
    }

    @PutMapping("/updateby/{id}")
    public User update(@PathVariable Integer id, @RequestBody User user) {
        return us.update(id, user);
    }

    @PatchMapping("/patchby/{id}")
    public User patch(@PathVariable Integer id, @RequestBody User user) {
        return us.patch(id, user);
    }

    @DeleteMapping("/deleteAll")
    public String deleteAll() {
        return us.deleteAll();
    }

    @DeleteMapping("/deleteby/{id}")
    public String deleteById(@PathVariable Integer id) {
        us.deleteByUserId(id);
        return "User deleted with id: " + id;
    }
    
    
    //getting pets by user id
    
    @GetMapping("/{id}/pets")
    public ResponseEntity<List<PetStore>> getpetsbyuserid(@PathVariable Integer id) 
    {
    	List<PetStore> pets = us.getpetsbyuserid(id); 
    	if(pets != null)
    	{
    		return ResponseEntity.ok(pets);
    	} 
    	else
    	{
    		return ResponseEntity.notFound().build(); 
    	}
    }
     
    @PostMapping("/{id}/pets/add")
    public ResponseEntity<String> addPetToUser(@PathVariable Integer id , @RequestBody PetStore p)
    {
    	boolean added = us.addPetToUser(id,p);
    	if(added)
    	{
    		return ResponseEntity.ok("Pet registered for user id" + id);
    	}
    	else
    	{
    		return ResponseEntity.badRequest().body(" User not foumd! Cannot add pet");
    	}
    }
    
    
    @DeleteMapping("/{id}/pets/deleteby/{petid}")
    public String deletepetfromuser(@PathVariable Integer id, @PathVariable Integer petid)
    {
    	return us.deletepetfromuser(id,petid);  
    }
    
    @DeleteMapping("/{id}/pets/deleteall")
    public String deleteAllPetsFromUser(@PathVariable Integer id)
    {
        return us.deleteAllPetsFromUser(id);
    }
    
    @PostMapping("/login")
    public ResponseEntity<?> Login(@RequestBody User newuser)
    {
    	Optional<User> user = us.getUserByEmailAndPassword(newuser.getEmail(), newuser.getPassword());
    	
    	if(user.isPresent())
    	{
    		return ResponseEntity.ok(user.get());
    		
    	}else {
    		return ResponseEntity.notFound().build(); 
    	}
    };
    
    @PostMapping("/login/forgotPass")
    public ResponseEntity<?> resetPassword(@RequestBody User newUser){

        String response = us.resetPassword(newUser.getEmail(), newUser.getPassword());

        if(response.equals("Password reset successful")){
            return new ResponseEntity<>(response, HttpStatus.OK);
        }

        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND); 
    }
    
    // Sending OTP 
    @PostMapping("/sendotp")
    public ResponseEntity<?> sendOtp(@RequestBody Map<String,String> body){
    		String email = body.get("email");
    		
    		if(email == null || email.isEmpty()) {
    			return ResponseEntity.badRequest().body("Email is Required!"); 
    		}
    		
    		String response = otp.sendOtp(email); 
    		return ResponseEntity.ok(response); 
    } 
    	
    	
    @PostMapping("/verifyotp")
    public ResponseEntity<?> verifyOtp(@RequestBody Map<String, String> body){

        String email = body.get("email");
        String otpValue = body.get("otp");

        if(email == null || otpValue == null || email.isEmpty() || otpValue.isEmpty()){
            return ResponseEntity.badRequest().body("Email and OTP required");
        }

        boolean isValid = otp.verifyOtp(email, otpValue);

        if(isValid){
            return ResponseEntity.ok("OTP verified successfully");
        } else{
            return ResponseEntity.status(400).body("Invalid OTP");
        } 
    }
    
    @PostMapping("/reset-password")
    public ResponseEntity<?> resetPassword(@RequestBody Map<String, String> body){

        String email = body.get("email");
        String newPassword = body.get("newPassword");
        String response = us.resetPassword(email, newPassword);
        if(response.equals("User not found")){
            return ResponseEntity.status(404).body(response);
        }
        return ResponseEntity.ok(response);
    }
    
    }
    
