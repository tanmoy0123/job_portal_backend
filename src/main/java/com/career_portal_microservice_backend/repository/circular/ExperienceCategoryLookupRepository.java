package com.career_portal_microservice_backend.repository.circular;

import com.career_portal_microservice_backend.model.circular.ExperienceCategoryLookup;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ExperienceCategoryLookupRepository extends JpaRepository<ExperienceCategoryLookup, Long> {
}