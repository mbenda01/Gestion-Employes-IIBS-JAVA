package com.gestion.core.factory;

import com.gestion.repositories.DepartmentRepository;
import com.gestion.repositories.EmployeeRepository;
import com.gestion.repositories.ServiceRepository;
import com.gestion.repositories.impl.DepartmentRepositoryImpl;
import com.gestion.repositories.impl.EmployeeRepositoryImpl;
import com.gestion.repositories.impl.ServiceRepositoryImpl;

/*
 Factory: cree les repositories selon le type d'entity
 Couplage Faible via interfaces
 */
public class RepositoryFactory {

    private RepositoryFactory() {}

    public static Object createRepository(EntityType type) {
        switch (type) {
            case DEPARTMENT:
                return new DepartmentRepositoryImpl();
            case SERVICE:
                return new ServiceRepositoryImpl();
            case EMPLOYEE:
                return new EmployeeRepositoryImpl();
            default:
                throw new IllegalArgumentException("Type Repository inconnu : " + type);
        }
    }

    public static DepartmentRepository departmentRepository() {
        return (DepartmentRepository) createRepository(EntityType.DEPARTMENT);
    }

    public static ServiceRepository serviceRepository() {
        return (ServiceRepository) createRepository(EntityType.SERVICE);
    }

    public static EmployeeRepository employeeRepository() {
        return (EmployeeRepository) createRepository(EntityType.EMPLOYEE);
    }
}