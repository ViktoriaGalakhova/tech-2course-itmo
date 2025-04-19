package com.app_with_database.Controller;

import com.app_with_database.Pet;
import com.app_with_database.Owner;
import com.app_with_database.Color;
import com.app_with_database.Service.PetService;
import com.app_with_database.Service.OwnerService;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class PetController {
    private final PetService petService;
    private final OwnerService ownerService;

    public PetController(PetService petService, OwnerService ownerService) {
        this.petService   = petService;
        this.ownerService = ownerService;
    }

    public Pet createPet(String name,
                         LocalDate birthDate,
                         String breed,
                         Color color,
                         long ownerId) {
        Owner owner = ownerService.findById(ownerId);
        if (owner == null) throw new IllegalArgumentException("Owner not found: " + ownerId);

        Pet p = new Pet();
        p.setName(name);
        p.setBirthDate(birthDate);
        p.setBreed(breed);
        p.setColor(color);
        p.setOwner(owner);
        return petService.create(p);
    }

    public List<Pet> listPets() {
        return petService.findAll();
    }

    public Optional<Pet> findPet(long id) {
        return Optional.ofNullable(petService.findById(id));
    }

    public Pet updatePet(long id,
                         String newName,
                         LocalDate newDate,
                         String newBreed,
                         Color newColor) {
        Pet p = petService.findById(id);
        if (p == null) throw new IllegalArgumentException("Pet not found: " + id);
        p.setName(newName);
        p.setBirthDate(newDate);
        p.setBreed(newBreed);
        p.setColor(newColor);
        return petService.update(p);
    }

    public void deletePet(long id) {
        petService.delete(id);
    }
}
