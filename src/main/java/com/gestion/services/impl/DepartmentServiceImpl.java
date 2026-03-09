package com.gestion.services.impl;

import com.gestion.core.validator.Validator;
import com.gestion.entities.Department;
import com.gestion.repositories.DepartmentRepository;
import com.gestion.services.DepartmentService;

import java.util.List;
import java.util.Optional;

public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository repository;
    public DepartmentServiceImpl(DepartmentRepository repository) {
        this.repository = repository;
    }

    @Override
    public Department createDepartment(String name, String location) {
        Validator.requireNotBlank(name, "Le nom du département");
        Validator.requireNotBlank(location, "La localisation");

        Department dept = new Department();
        dept.setName(name.trim());
        dept.setLocation(location.trim());
        return repository.save(dept);
    }

    @Override
    public List<Department> getAllDepartments() {
        return repository.findAll();
    }

    @Override
    public Optional<Department> getById(Long id) {
        return repository.findById(id);
    }

    @Override
    public boolean exists(Long id) {
        return repository.existsById(id);
    }
}