package com.example.PetStore.controller;

import java.util.List; 

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.PetStore.entity.PetStore;
import com.example.PetStore.service.PetStoreService;

@RestController
@CrossOrigin(origins = "*")  	
@RequestMapping("/pets")
public class PetStoreController {

    @Autowired
    private PetStoreService ps;

    @GetMapping("/test")
    public String test() {
        return "Pet Controller Working";
    }

    @PostMapping("/add")
    public PetStore addPet(@RequestBody PetStore pet) {
        return ps.addPet(pet);
    }
    
    @PostMapping("/addall")
    public List<PetStore> addAllPets(@RequestBody List<PetStore> pets) {
        return ps.addAll(pets); 
    }

    @GetMapping("/getall")
    public List<PetStore> fetchAll() {
        return ps.fetchAll();
    }

    @GetMapping("/getBy/{id}")
    public PetStore findById(@PathVariable Integer id) {
        return ps.findById(id);
    }

    @PutMapping("/updateby/{id}")
    public PetStore update(@PathVariable Integer id, @RequestBody PetStore pet) {
        return ps.update(id, pet);
    }

    @PatchMapping("/patchby/{id}")
    public PetStore patch(@PathVariable Integer id, @RequestBody PetStore pet) {
        return ps.patch(id, pet);  
    }

    @DeleteMapping("/deleteAll")
    public String deleteAll() {
        return ps.deleteAll();
    }
    
    @DeleteMapping("/deleteby/{id}")
	public String deleteById(@PathVariable Integer id) {
		ps.deleteByPetId(id);
		return "Event deleted successfully with id: " + id; 
	};
    

}