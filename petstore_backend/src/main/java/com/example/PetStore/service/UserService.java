package com.example.PetStore.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.PetStore.entity.PetStore;
import com.example.PetStore.entity.User;
import com.example.PetStore.repo.PetStoreRepo;
import com.example.PetStore.repo.UserRepo;

@Service
public class UserService {

    @Autowired
    private UserRepo ur;
    
    @Autowired
    private PetStoreRepo pr;
    
    @Autowired 
    private EmailService emailservice;

    public User addUser(User user) {
        User savedUser = ur.save(user);

        String subject = "Welcome to Petstore";
        String body = "Hello " + user.getName() + ",\n\n" +
                "Welcome to Petstore\n" +
                "Your registration was successful, we are excited to have you with us!!\n" + "heres your bonus of 50,000" +
                "Warm regards,\n" +
                "Petstore.com team";

        System.out.println("Email is sent to the user: " + user.getEmail());
        emailservice.sendEmail(user.getEmail(),subject,body);

        return savedUser;
    }

    public List<User> addAll(List<User> users) {
        return ur.saveAll(users);
    }

    public List<User> fetchAll() {
        return ur.findAll();
    }

    public User findById(Integer id) {
        return ur.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
    }

    public User update(Integer id, User user) {

        User existing = ur.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));

        existing.setName(user.getName());
        existing.setEmail(user.getEmail());

        return ur.save(existing); 
    }

    public User patch(Integer id, User user) {

        User existing = ur.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));

        if (user.getName() != null) {
            existing.setName(user.getName());
        }

        if (user.getEmail() != null) {
            existing.setEmail(user.getEmail());
        }

        return ur.save(existing);
    }

    public String deleteAll() {
        ur.deleteAll();
        return "All users deleted";
    }

    public void deleteByUserId(Integer id) {
        ur.deleteById(id);
    }

	public List<PetStore> getpetsbyuserid(Integer id) {
		
		Optional<User> u = ur.findById(id);
		
		return u.map(User::getPets).orElse(null); 
	}
	//assigning pet to user 
	public boolean addPetToUser(Integer id, PetStore p) {
		Optional<User> u = ur.findById(id);
		if(u.isPresent())
		{
			User existing = u.get();
			p.setUser(existing);
			pr.save(p);
			return true;
		}
		return false; 
	}

	public String deletepetfromuser(Integer id, Integer petid) {
		User existing = ur.findById(id).orElseThrow(()-> new RuntimeException("User not found"));
		PetStore pet = pr.findById(petid).orElseThrow(()-> new RuntimeException("pet not found"));
		
		if(!pet.getUser().getId().equals(id))
		{
			throw new RuntimeException("This pet doesnt belong to this user");
		}
		
//		pr.delete(pet); // deletes whole row in DB
		pet.setUser(null);
		pr.save(pet);
		return "pet with this id " +petid+ "for this user" +id+"is deleted ";
		
	}

	//deletes all pet assigned to user
	@Transactional
	public String deleteAllPetsFromUser(Integer id) {

	    User existing = ur.findById(id)
	            .orElseThrow(() -> new RuntimeException("User not found"));

	    List<PetStore> pets = existing.getPets();

	    for (PetStore pet : pets) {

	        if(pet.getName().equals("Dog")) {
	            throw new RuntimeException("Error occurred, rollback triggered");
	        }

	        pet.setUser(null);
	    }

	    pr.saveAll(pets);
	    return "All pets removed";
	}

	public Optional<User> getUserByEmailAndPassword(String email, String password) {

	    User existing = ur.findByEmailAndPassword(email, password);

	    if(existing == null) {
	        throw new RuntimeException("Invalid email and password");
	    }

	    return Optional.of(existing);
	}

	

//	public Optional<User>  (User newUser) {
//
//	    User user = ur.findByEmail(newUser.getEmail());
//
//	    if(user != null) {
//	        user.setPassword(newUser.getPassword());
//	        ur.save(user);
//	        return Optional.of(user);
//	    } 
//	    else {
//	        throw new RuntimeException("User not found with this email: " + newUser.getEmail());
//	    }
//
//		
//		
//	}

	public String resetPassword(String email, String newPassword){

	    email = email.trim();  

	    Optional<User> userOpt = ur.findByEmail(email);

	    if(userOpt.isEmpty()){
	        return "User not found";
	    }

	    User user = userOpt.get();
	    user.setPassword(newPassword);
	    ur.save(user);

	    return "Password reset successful";
	}
	
	}