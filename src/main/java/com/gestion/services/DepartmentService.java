package com.gestion.services;

import com.gestion.entities.Department;
import java.util.List;
import java.util.Optional;

public interface DepartmentService {
    Department createDepartment(String name, String location);
    List<Department> getAllDepartments();
    Optional<Department> getById(Long id);
    boolean exists(Long id);
}