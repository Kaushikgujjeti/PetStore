package com.example.PetStore.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.PetStore.entity.PetStore;
import com.example.PetStore.repo.PetStoreRepo;

@Service
public class PetStoreService {

    @Autowired
    private PetStoreRepo pr;

    public PetStore addPet(PetStore pet) {
        return pr.save(pet);
    }

    public List<PetStore> fetchAll() {
        return pr.findAll();
    }

    public PetStore findById(Integer id) {
        return pr.findById(id)
                .orElseThrow(() -> new RuntimeException("Pet not found with id: " + id));
    }

    public PetStore update(Integer id, PetStore pet) {

        PetStore existing = pr.findById(id)
                .orElseThrow(() -> new RuntimeException("Pet not found with id: " + id));

        existing.setName(pet.getName());
        existing.setBreed(pet.getBreed());
        existing.setAge(pet.getAge());
        existing.setGender(pet.getGender());
        existing.setStatus(pet.getStatus());
        existing.setPrice(pet.getPrice());
        existing.setImage(pet.getImage());

        return pr.save(existing);
    }

    public PetStore patch(Integer id, PetStore pet) {

        PetStore existing = pr.findById(id)
                .orElseThrow(() -> new RuntimeException("Pet not found with id: " + id));

        if (pet.getName() != null)
            existing.setName(pet.getName());

        if (pet.getBreed() != null)
            existing.setBreed(pet.getBreed());

        if (pet.getAge() != null)
            existing.setAge(pet.getAge());

        if (pet.getGender() != null)
            existing.setGender(pet.getGender());

        if (pet.getStatus() != null)
            existing.setStatus(pet.getStatus());

        if (pet.getPrice() != null)
            existing.setPrice(pet.getPrice());

        if (pet.getImage() != null)
            existing.setImage(pet.getImage());

        return pr.save(existing);
    }

    public String deleteAll() {
        pr.deleteAll();
        return "All pets deleted";
    }

    public void deleteByPetId(Integer id) {
		pr.deleteById(id);
	} 
    
    public List<PetStore> addAll(List<PetStore> pets) {
        return pr.saveAll(pets);
    }


	

}