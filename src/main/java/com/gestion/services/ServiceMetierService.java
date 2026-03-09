package com.gestion.services;

import com.gestion.entities.Employee;
import com.gestion.entities.Service;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface ServiceMetierService {
    Service createService(String name, BigDecimal budget, Long departmentId, Long chiefId);
    Service assignChief(Long serviceId, Long chiefId);
    Optional<Employee> getChiefOfService(Long serviceId);
    List<Service> getAllServices();
    Optional<Service> getById(Long id);
    boolean exists(Long id);
}