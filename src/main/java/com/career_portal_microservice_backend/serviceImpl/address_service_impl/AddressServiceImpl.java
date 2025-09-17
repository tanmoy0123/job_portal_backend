package com.career_portal_microservice_backend.serviceImpl.address_service_impl;

import com.career_portal_microservice_backend.dto.addressLookup.DivisionDTO;
import com.career_portal_microservice_backend.dto.addressLookup.DistrictDTO;
import com.career_portal_microservice_backend.dto.addressLookup.PoliceStationDTO;
import com.career_portal_microservice_backend.dto.addressLookup.PostOfficeDTO;
import com.career_portal_microservice_backend.dto.addressLookup.VillageDTO;
import com.career_portal_microservice_backend.model.addressLookup.AddressDivision;
import com.career_portal_microservice_backend.model.addressLookup.District;
import com.career_portal_microservice_backend.model.addressLookup.PoliceStation;
import com.career_portal_microservice_backend.model.addressLookup.PostOffice;
import com.career_portal_microservice_backend.model.addressLookup.Village;
import com.career_portal_microservice_backend.repository.addressLookup.AddressDivisionRepository;
import com.career_portal_microservice_backend.repository.addressLookup.DistrictRepository;
import com.career_portal_microservice_backend.repository.addressLookup.PoliceStationRepository;
import com.career_portal_microservice_backend.repository.addressLookup.PostOfficeRepository;
import com.career_portal_microservice_backend.repository.addressLookup.VillageRepository;
import com.career_portal_microservice_backend.service.address_service.AddressService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AddressServiceImpl implements AddressService {

    private final AddressDivisionRepository divisionRepo;
    private final DistrictRepository districtRepo;
    private final PoliceStationRepository policeRepo;
    private final PostOfficeRepository postRepo;
    private final VillageRepository villageRepo;

    public AddressServiceImpl(AddressDivisionRepository divisionRepo, DistrictRepository districtRepo, PoliceStationRepository policeRepo,
                              PostOfficeRepository postRepo, VillageRepository villageRepo) {
        this.divisionRepo = divisionRepo;
        this.districtRepo = districtRepo;
        this.policeRepo = policeRepo;
        this.postRepo = postRepo;
        this.villageRepo = villageRepo;
    }

    @Override
    public List<DivisionDTO> getAllDivisions() {
        List<AddressDivision> divisions = divisionRepo.findAll();
        List<DivisionDTO> dtos = new ArrayList<>();
        for (AddressDivision d : divisions) {
            dtos.add(new DivisionDTO(d.getId(), d.getName()));
        }
        return dtos;
    }

    @Override
    public List<DistrictDTO> getDistrictsByDivisionId(Long divisionId) {
        // Step 1: Fetch all District entities where the division ID matches
        List<District> districts = districtRepo.findByAddressDivisionId(divisionId);

        // Step 2: Prepare a list to store the converted DistrictDTOs
        List<DistrictDTO> dtos = new ArrayList<>();

        // Step 3: Convert each District entity to DistrictDTO and add to the list
        for (District d : districts) {
            dtos.add(new DistrictDTO(d.getId(), d.getName()));
        }

        // Step 4: Return the list of DTOs
        return dtos;
    }

    @Override
    public List<PoliceStationDTO> getPoliceStationsByDistrictId(Long districtId) {
        // Step 1: Fetch all PoliceStation entities where the district ID matches
        List<PoliceStation> stations = policeRepo.findByDistrictId(districtId);

        // Step 2: Prepare a list to store the converted PoliceStationDTOs
        List<PoliceStationDTO> dtos = new ArrayList<>();

        // Step 3: Convert each PoliceStation entity to DTO and add to the list
        for (PoliceStation p : stations) {
            dtos.add(new PoliceStationDTO(p.getId(), p.getName()));
        }

        // Step 4: Return the list of DTOs
        return dtos;
    }

    @Override
    public List<PostOfficeDTO> getPostOfficesByPoliceStationId(Long policeStationId) {
        // Step 1: Fetch all PostOffice entities where the police station ID matches
        List<PostOffice> postOffices = postRepo.findByPoliceStationId(policeStationId);

        // Step 2: Prepare a list to store the converted PostOfficeDTOs
        List<PostOfficeDTO> dtos = new ArrayList<>();

        // Step 3: Convert each PostOffice entity to DTO and add to the list
        for (PostOffice p : postOffices) {
            dtos.add(new PostOfficeDTO(p.getId(), p.getName()));
        }

        // Step 4: Return the list of DTOs
        return dtos;
    }

    @Override
    public List<VillageDTO> getVillagesByPostOfficeId(Long postOfficeId) {
        // Step 1: Fetch all Village entities where the post office ID matches
        List<Village> villages = villageRepo.findByPostOfficeId(postOfficeId);

        // Step 2: Prepare a list to store the converted VillageDTOs
        List<VillageDTO> dtos = new ArrayList<>();

        // Step 3: Convert each Village entity to DTO and add to the list
        for (Village v : villages) {
            dtos.add(new VillageDTO(v.getId(), v.getName()));
        }

        // Step 4: Return the list of DTOs
        return dtos;
    }

}
