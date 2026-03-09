package com.gestion.repositories;

import com.gestion.entities.Employee;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface EmployeeRepository {
    Employee save(Employee employee);
    Optional<Employee> findById(Long id);
    List<Employee> findAllWithDetails();
    List<Employee> findByServiceId(Long serviceId);
    List<Employee> findWithoutManager();
    List<Employee> findAllChiefs();
    List<Employee> findBySalaryGreaterThan(BigDecimal threshold);
    List<Object[]> countByService();
    List<Object[]> salaryMassByService();
    boolean existsById(Long id);
}