package com.career_portal_microservice_backend.repository.addressLookup;

import com.career_portal_microservice_backend.model.addressLookup.District;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DistrictRepository extends JpaRepository<District, Long> {
    List<District> findByAddressDivisionId(Long divisionId);
    List<District> findByAddressDivisionName(String divisionName);
}