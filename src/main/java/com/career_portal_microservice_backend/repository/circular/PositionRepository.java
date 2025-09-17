package com.career_portal_microservice_backend.repository.circular;

import com.career_portal_microservice_backend.model.circular.Position;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PositionRepository extends JpaRepository<Position, Long> {
}