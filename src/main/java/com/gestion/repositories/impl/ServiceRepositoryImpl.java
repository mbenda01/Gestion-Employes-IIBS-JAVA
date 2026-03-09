package com.gestion.repositories.impl;

import com.gestion.core.factory.JPAUtil;
import com.gestion.entities.Service;
import com.gestion.repositories.ServiceRepository;
import jakarta.persistence.EntityManager;

import java.util.List;
import java.util.Optional;

public class ServiceRepositoryImpl implements ServiceRepository {

    @Override
    public Service save(Service service) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(service);
            em.getTransaction().commit();
            return service;
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    @Override
    public Service update(Service service) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            Service merged = em.merge(service);
            em.getTransaction().commit();
            return merged;
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    @Override
    public Optional<Service> findById(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            List<Service> results = em.createQuery(
                "SELECT s FROM Service s " +
                "LEFT JOIN FETCH s.department " +
                "LEFT JOIN FETCH s.chief " +
                "WHERE s.id = :id", Service.class)
                .setParameter("id", id)
                .getResultList();
            return results.isEmpty() ? Optional.empty() : Optional.of(results.get(0));
        } finally {
            em.close();
        }
    }

    @Override
    public List<Service> findAll() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery(
                "SELECT s FROM Service s " +
                "LEFT JOIN FETCH s.department " +
                "LEFT JOIN FETCH s.chief " +
                "ORDER BY s.name", Service.class)
                .getResultList();
        } finally {
            em.close();
        }
    }

    @Override
    public boolean existsById(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            Long count = em.createQuery(
                "SELECT COUNT(s) FROM Service s WHERE s.id = :id",
                Long.class)
                .setParameter("id", id)
                .getSingleResult();
            return count > 0;
        } finally {
            em.close();
        }
    }
}