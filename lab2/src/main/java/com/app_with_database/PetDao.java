package com.app_with_database;

import com.app_with_database.Pet;
import jakarta.persistence.EntityManager;

public class PetDao extends GenericDaoImpl<Pet> {
    public PetDao(EntityManager em) {
        super(em, Pet.class);
    }
}