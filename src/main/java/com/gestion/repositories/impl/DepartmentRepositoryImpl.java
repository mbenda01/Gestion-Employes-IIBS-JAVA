package com.gestion.repositories.impl;

import com.gestion.core.factory.JPAUtil;
import com.gestion.entities.Department;
import com.gestion.repositories.DepartmentRepository;
import jakarta.persistence.EntityManager;

import java.util.List;
import java.util.Optional;

public class DepartmentRepositoryImpl implements DepartmentRepository {

    @Override
    public Department save(Department department) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(department);
            em.getTransaction().commit();
            return department;
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    @Override
    public Optional<Department> findById(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            Department dept = em.find(Department.class, id);
            return Optional.ofNullable(dept);
        } finally {
            em.close();
        }
    }

    @Override
    public List<Department> findAll() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery(
                "SELECT d FROM Department d ORDER BY d.name",
                Department.class)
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
                "SELECT COUNT(d) FROM Department d WHERE d.id = :id",
                Long.class)
                .setParameter("id", id)
                .getSingleResult();
            return count > 0;
        } finally {
            em.close();
        }
    }
}
