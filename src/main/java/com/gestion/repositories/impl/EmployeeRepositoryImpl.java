package com.gestion.repositories.impl;

import com.gestion.core.factory.JPAUtil;
import com.gestion.entities.Employee;
import com.gestion.repositories.EmployeeRepository;
import jakarta.persistence.EntityManager;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public class EmployeeRepositoryImpl implements EmployeeRepository {

    @Override
    public Employee save(Employee employee) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(employee);
            em.getTransaction().commit();
            return employee;
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    @Override
    public Optional<Employee> findById(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            List<Employee> results = em.createQuery(
                "SELECT e FROM Employee e " +
                "LEFT JOIN FETCH e.service s " +
                "LEFT JOIN FETCH s.department " +
                "LEFT JOIN FETCH e.manager " +
                "WHERE e.id = :id", Employee.class)
                .setParameter("id", id)
                .getResultList();
            return results.isEmpty() ? Optional.empty() : Optional.of(results.get(0));
        } finally {
            em.close();
        }
    }

    @Override
    public List<Employee> findAllWithDetails() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery(
                "SELECT DISTINCT e FROM Employee e " +
                "LEFT JOIN FETCH e.service s " +
                "LEFT JOIN FETCH s.department " +
                "LEFT JOIN FETCH e.manager " +
                "ORDER BY e.lastName, e.firstName", Employee.class)
                .getResultList();
        } finally {
            em.close();
        }
    }

    @Override
    public List<Employee> findByServiceId(Long serviceId) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery(
                "SELECT e FROM Employee e " +
                "LEFT JOIN FETCH e.service s " +
                "LEFT JOIN FETCH s.department " +
                "LEFT JOIN FETCH e.manager " +
                "WHERE s.id = :serviceId " +
                "ORDER BY e.lastName", Employee.class)
                .setParameter("serviceId", serviceId)
                .getResultList();
        } finally {
            em.close();
        }
    }

    @Override
    public List<Employee> findWithoutManager() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery(
                "SELECT e FROM Employee e " +
                "LEFT JOIN FETCH e.service s " +
                "LEFT JOIN FETCH s.department " +
                "WHERE e.manager IS NULL " +
                "ORDER BY e.lastName", Employee.class)
                .getResultList();
        } finally {
            em.close();
        }
    }

    @Override
    public List<Employee> findAllChiefs() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery(
                "SELECT DISTINCT e FROM Employee e " +
                "LEFT JOIN FETCH e.service s " +
                "WHERE e IN " +
                "(SELECT srv.chief FROM Service srv WHERE srv.chief IS NOT NULL) " +
                "ORDER BY e.lastName", Employee.class)
                .getResultList();
        } finally {
            em.close();
        }
    }

    @Override
    public List<Employee> findBySalaryGreaterThan(BigDecimal threshold) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery(
                "SELECT e FROM Employee e " +
                "LEFT JOIN FETCH e.service s " +
                "LEFT JOIN FETCH s.department " +
                "WHERE e.salary > :threshold " +
                "ORDER BY e.salary DESC", Employee.class)
                .setParameter("threshold", threshold)
                .getResultList();
        } finally {
            em.close();
        }
    }

    @Override
    public List<Object[]> countByService() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery(
                "SELECT s.name, COUNT(e) FROM Employee e " +
                "JOIN e.service s " +
                "GROUP BY s.name ORDER BY s.name", Object[].class)
                .getResultList();
        } finally {
            em.close();
        }
    }

    @Override
    public List<Object[]> salaryMassByService() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery(
                "SELECT s.name, SUM(e.salary) FROM Employee e " +
                "JOIN e.service s " +
                "GROUP BY s.name ORDER BY s.name", Object[].class)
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
                "SELECT COUNT(e) FROM Employee e WHERE e.id = :id",
                Long.class)
                .setParameter("id", id)
                .getSingleResult();
            return count > 0;
        } finally {
            em.close();
        }
    }
}