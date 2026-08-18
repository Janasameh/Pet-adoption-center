package com.example.demo.controller;

import com.example.demo.model.Pet;
import com.example.demo.service.PetService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pets")
public class PetController {

    private final PetService petService;

    public PetController(PetService petService) {
        this.petService = petService;
    }

    // GET /api/pets — returns all pets
    @GetMapping
    public ResponseEntity<List<Pet>> getAllPets() {
        return ResponseEntity.ok(petService.getAllPets());
    }

    // GET /api/pets/available — returns only unadopted pets
    @GetMapping("/available")
    public ResponseEntity<List<Pet>> getAvailablePets() {
        return ResponseEntity.ok(petService.getAvailablePets());
    }

    // GET /api/pets/{id} — returns a single pet or 404
    @GetMapping("/{id}")
    public ResponseEntity<Pet> getPetById(@PathVariable Long id) {
        return petService.getPetById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/pets — adds a new pet (requires valid body)
    @PostMapping
    public ResponseEntity<Pet> addPet(@Valid @RequestBody Pet pet) {
        Pet saved = petService.addPet(pet);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // PATCH /api/pets/{id}/adopt — marks a pet as adopted
    @PatchMapping("/{id}/adopt")
    public ResponseEntity<Pet> adoptPet(@PathVariable Long id) {
        return petService.adoptPet(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE /api/pets/{id} — removes a pet
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePet(@PathVariable Long id) {
        boolean removed = petService.deletePet(id);
        return removed
                ? ResponseEntity.noContent().build()  // 204 — deleted successfully
                : ResponseEntity.notFound().build();   // 404 — pet didn't exist
    }
}
