package com.career_portal_microservice_backend.repository.addressLookup;

import com.career_portal_microservice_backend.model.addressLookup.Village;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VillageRepository extends JpaRepository<Village, Long> {
    List<Village> findByPostOfficeId(Long postOfficeId);
    List<Village> findByPostOfficeName(String postOfficeName);
}
