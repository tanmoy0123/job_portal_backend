package com.career_portal_microservice_backend.repository.circular;

import com.career_portal_microservice_backend.model.circular.Circular;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CircularRepository extends JpaRepository<Circular, Long> {
    List<Circular> findAllByActiveStatus(Integer active);

    Optional<Circular> findByCircularNumberIgnoreCase(String circularNumber);
}
