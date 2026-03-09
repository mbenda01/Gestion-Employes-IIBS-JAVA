package com.gestion.repositories;

import com.gestion.entities.Service;
import java.util.List;
import java.util.Optional;


public interface ServiceRepository {
    Service save(Service service);
    Service update(Service service);
    Optional<Service> findById(Long id);
    List<Service> findAll();
    boolean existsById(Long id);
}