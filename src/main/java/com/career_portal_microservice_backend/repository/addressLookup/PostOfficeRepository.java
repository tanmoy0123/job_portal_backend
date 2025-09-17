package com.career_portal_microservice_backend.repository.addressLookup;

import com.career_portal_microservice_backend.model.addressLookup.PostOffice;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PostOfficeRepository extends JpaRepository<PostOffice, Long> {
    List<PostOffice> findByPoliceStationId(Long policeStationId);
    List<PostOffice> findByPoliceStationName(String policeStationName);
}