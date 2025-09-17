package com.career_portal_microservice_backend.service.address_service;

import com.career_portal_microservice_backend.dto.addressLookup.DivisionDTO;
import com.career_portal_microservice_backend.dto.addressLookup.DistrictDTO;
import com.career_portal_microservice_backend.dto.addressLookup.PoliceStationDTO;
import com.career_portal_microservice_backend.dto.addressLookup.PostOfficeDTO;
import com.career_portal_microservice_backend.dto.addressLookup.VillageDTO;

import java.util.List;

public interface AddressService {
    List<DivisionDTO> getAllDivisions();
    List<DistrictDTO> getDistrictsByDivisionId(Long divisionId);
    List<PoliceStationDTO> getPoliceStationsByDistrictId(Long districtId);
    List<PostOfficeDTO> getPostOfficesByPoliceStationId(Long policeStationId);
    List<VillageDTO> getVillagesByPostOfficeId(Long postOfficeId);
}