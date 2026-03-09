package com.gestion.services.impl;

import com.gestion.core.validator.Validator;
import com.gestion.entities.Department;
import com.gestion.entities.Employee;
import com.gestion.entities.Service;
import com.gestion.repositories.DepartmentRepository;
import com.gestion.repositories.EmployeeRepository;
import com.gestion.repositories.ServiceRepository;
import com.gestion.services.ServiceMetierService;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public class ServiceMetierServiceImpl implements ServiceMetierService {

    private final ServiceRepository    serviceRepo;
    private final DepartmentRepository deptRepo;
    private final EmployeeRepository   employeeRepo;

    public ServiceMetierServiceImpl(
            ServiceRepository serviceRepo,
            DepartmentRepository deptRepo,
            EmployeeRepository employeeRepo) {
        this.serviceRepo  = serviceRepo;
        this.deptRepo     = deptRepo;
        this.employeeRepo = employeeRepo;
    }

    @Override
    public Service createService(String name, BigDecimal budget, Long departmentId, Long chiefId) {
        Validator.requireNotBlank(name, "Le nom du service");
        Validator.requirePositive(budget, "Le budget");

        Optional<Department> deptOpt = deptRepo.findById(departmentId);
        if (deptOpt.isEmpty()) {
            throw new IllegalArgumentException("Département introuvable (id=" + departmentId + ").");
        }

        Employee chief = null;
        if (chiefId != null) {
            Optional<Employee> chiefOpt = employeeRepo.findById(chiefId);
            if (chiefOpt.isEmpty()) {
                throw new IllegalArgumentException("Chef introuvable (id=" + chiefId + ").");
            }
            chief = chiefOpt.get();
        }

        Service service = new Service();
        service.setName(name.trim());
        service.setBudget(budget);
        service.setDepartment(deptOpt.get());
        service.setChief(chief);
        return serviceRepo.save(service);
    }

    @Override
    public Service assignChief(Long serviceId, Long chiefId) {
        Optional<Service> serviceOpt = serviceRepo.findById(serviceId);
        if (serviceOpt.isEmpty()) {
            throw new IllegalArgumentException("Service introuvable (id=" + serviceId + ").");
        }

        Optional<Employee> chiefOpt = employeeRepo.findById(chiefId);
        if (chiefOpt.isEmpty()) {
            throw new IllegalArgumentException("Employé introuvable (id=" + chiefId + ").");
        }

        Service service = serviceOpt.get();
        service.setChief(chiefOpt.get());
        return serviceRepo.update(service);
    }

    @Override
    public Optional<Employee> getChiefOfService(Long serviceId) {
        Optional<Service> serviceOpt = serviceRepo.findById(serviceId);
        if (serviceOpt.isEmpty()) {
            throw new IllegalArgumentException("Service introuvable (id=" + serviceId + ").");
        }
        return Optional.ofNullable(serviceOpt.get().getChief());
    }

    @Override
    public List<Service> getAllServices() {
        return serviceRepo.findAll();
    }

    @Override
    public Optional<Service> getById(Long id) {
        return serviceRepo.findById(id);
    }

    @Override
    public boolean exists(Long id) {
        return serviceRepo.existsById(id);
    }
}