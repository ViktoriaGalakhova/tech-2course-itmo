package com.app_with_database;

import jakarta.persistence.EntityManager;
import java.util.List;

public class GenericDaoImpl<T> implements GenericDao<T> {
    protected final EntityManager em;
    private final Class<T> entityClass;

    public GenericDaoImpl(EntityManager em, Class<T> entityClass) {
        this.em = em;
        this.entityClass = entityClass;
    }

    @Override
    public T save(T entity) {
        em.getTransaction().begin();
        em.persist(entity);
        em.getTransaction().commit();
        return entity;
    }

    @Override
    public void deleteById(long id) {
        em.getTransaction().begin();
        T ref = em.find(entityClass, id);
        if (ref != null) em.remove(ref);
        em.getTransaction().commit();
    }

    @Override
    public void deleteByEntity(T entity) {
        em.getTransaction().begin();
        em.remove(em.contains(entity) ? entity : em.merge(entity));
        em.getTransaction().commit();
    }

    @Override
    public void deleteAll() {
        em.getTransaction().begin();
        em.createQuery("DELETE FROM " + entityClass.getSimpleName()).executeUpdate();
        em.getTransaction().commit();
    }

    @Override
    public T update(T entity) {
        em.getTransaction().begin();
        T merged = em.merge(entity);
        em.getTransaction().commit();
        return merged;
    }

    @Override
    public T getById(long id) {
        return em.find(entityClass, id);
    }

    @Override
    public List<T> getAll() {
        return em.createQuery("FROM " + entityClass.getSimpleName(), entityClass).getResultList();
    }
}