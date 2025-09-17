package com.career_portal_microservice_backend.repository.educationLookup;

import com.career_portal_microservice_backend.model.educationLookup.EducationLookUp;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EducationLookupRepository  extends JpaRepository<EducationLookUp, Long> {
    List<EducationLookUp> findByLevelOfEducation(String levelOfEducation);
}