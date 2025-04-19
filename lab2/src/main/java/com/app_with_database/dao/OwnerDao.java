package com.app_with_database.dao;

import com.app_with_database.GenericDaoImpl;
import com.app_with_database.Owner;
import jakarta.persistence.EntityManager;

public class OwnerDao extends GenericDaoImpl<Owner> {
    public OwnerDao(EntityManager em) {
        super(em, Owner.class);
    }
}