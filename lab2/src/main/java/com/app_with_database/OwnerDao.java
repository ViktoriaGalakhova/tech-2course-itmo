package com.app_with_database;

import com.app_with_database.Owner;
import jakarta.persistence.EntityManager;

public class OwnerDao extends GenericDaoImpl<Owner> {
    public OwnerDao(EntityManager em) {
        super(em, Owner.class);
    }
}