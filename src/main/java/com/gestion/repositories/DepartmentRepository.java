package com.gestion.repositories;

import com.gestion.entities.Department;
import java.util.List;
import java.util.Optional;

public interface DepartmentRepository {
    Department save(Department department);
    Optional<Department> findById(Long id);
    List<Department> findAll();
    boolean existsById(Long id);
}