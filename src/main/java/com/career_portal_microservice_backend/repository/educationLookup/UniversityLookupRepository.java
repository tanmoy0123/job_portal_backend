package com.career_portal_microservice_backend.repository.educationLookup;

import com.career_portal_microservice_backend.model.educationLookup.UniversityLookup;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UniversityLookupRepository extends JpaRepository<UniversityLookup, Long> {

    List<UniversityLookup> findByBoardName(String boardName);

}