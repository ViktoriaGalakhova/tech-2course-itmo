package com.app_with_database.Service;

import com.app_with_database.Dao.PetDao;
import com.app_with_database.Pet;

import java.util.List;

public class PetService {
    private final PetDao dao;

    public PetService(PetDao dao) {
        this.dao = dao;
    }

    public Pet create(Pet pet) { return dao.save(pet); }
    public Pet update(Pet pet) { return dao.update(pet); }
    public void delete(long id) { dao.deleteById(id); }
    public Pet findById(long id) { return dao.getById(id); }
    public List<Pet> findAll() { return dao.getAll(); }
}