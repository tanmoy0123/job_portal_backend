package com.career_portal_microservice_backend.repository.circular;

import com.career_portal_microservice_backend.model.circular.CircularApplication;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CircularApplicationRepository extends JpaRepository<CircularApplication, Long> {
    boolean existsByCircularNumberAndCareerId(String circularNumber, Integer careerId);
}