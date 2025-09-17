package com.career_portal_microservice_backend.repository.addressLookup;

import com.career_portal_microservice_backend.model.addressLookup.PoliceStation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PoliceStationRepository extends JpaRepository<PoliceStation, Long> {
    List<PoliceStation> findByDistrictId(Long districtId);
    List<PoliceStation> findByDistrictName(String districtName);
}
