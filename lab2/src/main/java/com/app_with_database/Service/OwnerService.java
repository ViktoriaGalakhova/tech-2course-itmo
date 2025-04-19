package com.app_with_database.Service;

import com.app_with_database.Dao.OwnerDao;
import com.app_with_database.Owner;

import java.util.List;

public class OwnerService {
    private final OwnerDao dao;

    public OwnerService(OwnerDao dao) {
        this.dao = dao;
    }

    public Owner create(Owner owner) { return dao.save(owner); }
    public Owner update(Owner owner) { return dao.update(owner); }
    public void delete(long id) { dao.deleteById(id); }
    public Owner findById(long id) { return dao.getById(id); }
    public List<Owner> findAll() { return dao.getAll(); }
}