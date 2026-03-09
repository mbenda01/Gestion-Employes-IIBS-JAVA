package com.gestion.core.factory;

import com.gestion.services.DepartmentService;
import com.gestion.services.EmployeeService;
import com.gestion.services.ServiceMetierService;
import com.gestion.services.impl.DepartmentServiceImpl;
import com.gestion.services.impl.EmployeeServiceImpl;
import com.gestion.services.impl.ServiceMetierServiceImpl;

public class ServiceFactory {

    private ServiceFactory() {}

    public static Object createService(EntityType type) {
        switch (type) {
            case DEPARTMENT:
                return new DepartmentServiceImpl(
                    RepositoryFactory.departmentRepository()
                );
            case SERVICE:
                return new ServiceMetierServiceImpl(
                    RepositoryFactory.serviceRepository(),
                    RepositoryFactory.departmentRepository(),
                    RepositoryFactory.employeeRepository()
                );
            case EMPLOYEE:
                return new EmployeeServiceImpl(
                    RepositoryFactory.employeeRepository(),
                    RepositoryFactory.serviceRepository()
                );
            default:
                throw new IllegalArgumentException("Type Service inconnu : " + type);
        }
    }

    public static DepartmentService departmentService() {
        return (DepartmentService) createService(EntityType.DEPARTMENT);
    }

    public static ServiceMetierService serviceMetierService() {
        return (ServiceMetierService) createService(EntityType.SERVICE);
    }

    public static EmployeeService employeeService() {
        return (EmployeeService) createService(EntityType.EMPLOYEE);
    }
}