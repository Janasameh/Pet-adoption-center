package com.example.demo.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "pets")
public class Pet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name is required")
    @Column(nullable = false)
    private String name;

    @NotBlank(message = "Species is required")
    @Column(nullable = false)
    private String species;

    @NotBlank(message = "Gender is required")
    private String gender;

    @Min(value = 0, message = "Age cannot be negative")
    @Max(value = 30, message = "Age seems unrealistic")
    private int age;

    private boolean spayed;
    private boolean adopted;

    public Pet() {}

    public Pet(String name, String species, String gender, int age, boolean spayed, boolean adopted) {
        this.name = name;
        this.species = species;
        this.gender = gender;
        this.age = age;
        this.spayed = spayed;
        this.adopted = adopted;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSpecies() { return species; }
    public void setSpecies(String species) { this.species = species; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public boolean isSpayed() { return spayed; }
    public void setSpayed(boolean spayed) { this.spayed = spayed; }

    public boolean isAdopted() { return adopted; }
    public void setAdopted(boolean adopted) { this.adopted = adopted; }
}
