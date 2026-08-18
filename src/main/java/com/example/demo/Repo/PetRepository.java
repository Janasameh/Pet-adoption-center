package com.example.demo.Repo;

import com.example.demo.model.Pet;
import java.util.List;
import java.util.Optional;

public interface PetRepository {
    List<Pet> findAll();

    Optional<Pet> findById(Long id);

    Pet save(Pet pet);

    boolean deleteById(Long id);
}
