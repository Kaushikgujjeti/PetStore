package com.example.PetStore.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.PetStore.entity.PetStore;

@Repository
public interface PetStoreRepo extends JpaRepository<PetStore, Integer> {

}