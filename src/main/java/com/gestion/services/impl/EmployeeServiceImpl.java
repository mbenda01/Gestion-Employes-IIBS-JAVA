package com.gestion.services.impl;

import com.gestion.core.validator.Validator;
import com.gestion.entities.Employee;
import com.gestion.entities.Gender;
import com.gestion.entities.Service;
import com.gestion.repositories.EmployeeRepository;
import com.gestion.repositories.ServiceRepository;
import com.gestion.services.EmployeeService;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepo;
    private final ServiceRepository  serviceRepo;

    public EmployeeServiceImpl(
            EmployeeRepository employeeRepo,
            ServiceRepository serviceRepo) {
        this.employeeRepo = employeeRepo;
        this.serviceRepo  = serviceRepo;
    }

    @Override
    public Employee createEmployee(
            String registrationNumber, String firstName, String lastName,
            String genderStr, LocalDate birthDate, LocalDate hireDate,
            BigDecimal salary, String email, String phone, String position,
            Long serviceId, Long managerId) {

        Validator.requireNotBlank(registrationNumber, "Le matricule");
        Validator.requireNotBlank(firstName, "Le prénom");
        Validator.requireNotBlank(lastName, "Le nom");
        Validator.requireNotBlank(email, "L'email");
        Validator.requireValidEmail(email);
        Validator.requirePositive(salary, "Le salaire");
        Validator.requireNonNull(hireDate, "La date d'embauche");

        Gender gender;
        try {
            gender = Gender.valueOf(genderStr.toUpperCase());
        } catch (Exception e) {
            throw new IllegalArgumentException("Genre invalide. Valeurs acceptées : M, F, AUTRE.");
        }

        Optional<Service> serviceOpt = serviceRepo.findById(serviceId);
        if (serviceOpt.isEmpty()) {
            throw new IllegalArgumentException("Service introuvable (id=" + serviceId + ").");
        }

        Employee manager = null;
        if (managerId != null) {
            Optional<Employee> managerOpt = employeeRepo.findById(managerId);
            if (managerOpt.isEmpty()) {
                throw new IllegalArgumentException("Manager introuvable (id=" + managerId + ").");
            }
            manager = managerOpt.get();
        }
        Employee employee = new Employee();
        employee.setRegistrationNumber(registrationNumber.trim());
        employee.setFirstName(firstName.trim());
        employee.setLastName(lastName.trim());
        employee.setGender(gender);
        employee.setBirthDate(birthDate);
        employee.setHireDate(hireDate);
        employee.setSalary(salary);
        employee.setEmail(email.trim());
        employee.setPhone(phone);
        employee.setPosition(position);
        employee.setService(serviceOpt.get());
        employee.setManager(manager);

        Employee saved = employeeRepo.save(employee);

        if (managerId != null && saved.getId().equals(managerId)) {
            throw new IllegalArgumentException("Un employé ne peut pas être son propre manager.");
        }

        return saved;
    }

    @Override
    public List<Employee> getAllWithDetails() {
        return employeeRepo.findAllWithDetails();
    }

    @Override
    public List<Employee> getByService(Long serviceId) {
        if (!serviceRepo.existsById(serviceId)) {
            throw new IllegalArgumentException("Service introuvable (id=" + serviceId + ").");
        }
        return employeeRepo.findByServiceId(serviceId);
    }

    @Override
    public List<Employee> getWithoutManager() {
        return employeeRepo.findWithoutManager();
    }

    @Override
    public List<Employee> getAllChiefs() {
        return employeeRepo.findAllChiefs();
    }

    @Override
    public List<Employee> getBySalaryGreaterThan(BigDecimal threshold) {
        Validator.requirePositive(threshold, "Le seuil salarial");
        return employeeRepo.findBySalaryGreaterThan(threshold);
    }

    @Override
    public List<Object[]> countByService() {
        return employeeRepo.countByService();
    }

    @Override
    public List<Object[]> salaryMassByService() {
        return employeeRepo.salaryMassByService();
    }

    @Override
    public boolean exists(Long id) {
        return employeeRepo.existsById(id);
    }
}