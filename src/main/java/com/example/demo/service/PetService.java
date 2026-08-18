package com.example.demo.service;

import com.example.demo.Repo.PetRepository;
import com.example.demo.model.Pet;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PetService {

    private final PetRepository petRepository;

    public PetService(PetRepository petRepository) {
        this.petRepository = petRepository;
    }

    public List<Pet> getAllPets() {
        return petRepository.findAll();
    }

    public Optional<Pet> getPetById(Long id) {
        return petRepository.findById(id);
    }

    public Pet addPet(Pet pet) {
        return petRepository.save(pet);
    }

    public Optional<Pet> adoptPet(Long id) {
        Optional<Pet> petOpt = petRepository.findById(id);
        petOpt.ifPresent(pet -> {
            pet.setAdopted(true);
            petRepository.deleteById(id);
            petRepository.save(pet);
        });
        return petOpt;
    }

    public boolean deletePet(Long id) {
        return petRepository.deleteById(id);
    }

    public List<Pet> getAvailablePets() {
        return petRepository.findAll()
                .stream()
                .filter(pet -> !pet.isAdopted())
                .toList();
    }
}
