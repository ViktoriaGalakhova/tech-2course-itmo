package com.app_with_database.Controller;

import com.app_with_database.Owner;
import com.app_with_database.Service.OwnerService;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class OwnerController {
    private final OwnerService service;

    public OwnerController(OwnerService service) {
        this.service = service;
    }

    public Owner createOwner(String name, LocalDate birthDate) {
        Owner o = new Owner();
        o.setName(name);
        o.setBirthDate(birthDate);
        return service.create(o);
    }

    public List<Owner> listOwners() {
        return service.findAll();
    }

    public Optional<Owner> findOwner(long id) {
        return Optional.ofNullable(service.findById(id));
    }

    public Owner updateOwner(long id, String newName, LocalDate newDate) {
        Owner o = service.findById(id);
        if (o == null) throw new IllegalArgumentException("Owner not found: " + id);
        o.setName(newName);
        o.setBirthDate(newDate);
        return service.update(o);
    }

    public void deleteOwner(long id) {
        service.delete(id);
    }
}
