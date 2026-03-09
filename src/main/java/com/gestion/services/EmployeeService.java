package com.gestion.services;

import com.gestion.entities.Employee;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface EmployeeService {
    Employee createEmployee(
        String registrationNumber,
        String firstName,
        String lastName,
        String gender,
        LocalDate birthDate,
        LocalDate hireDate,
        BigDecimal salary,
        String email,
        String phone,
        String position,
        Long serviceId,
        Long managerId
    );

    List<Employee> getAllWithDetails();
    List<Employee> getByService(Long serviceId);
    List<Employee> getWithoutManager();
    List<Employee> getAllChiefs();
    List<Employee> getBySalaryGreaterThan(BigDecimal threshold);
    List<Object[]> countByService();
    List<Object[]> salaryMassByService();
    boolean exists(Long id);
}