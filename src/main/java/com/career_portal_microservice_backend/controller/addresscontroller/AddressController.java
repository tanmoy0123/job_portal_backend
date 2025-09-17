package com.career_portal_microservice_backend.controller.addresscontroller;

import com.career_portal_microservice_backend.dto.addressLookup.DivisionDTO;
import com.career_portal_microservice_backend.dto.addressLookup.DistrictDTO;
import com.career_portal_microservice_backend.dto.addressLookup.PoliceStationDTO;
import com.career_portal_microservice_backend.dto.addressLookup.PostOfficeDTO;
import com.career_portal_microservice_backend.dto.addressLookup.VillageDTO;
import com.career_portal_microservice_backend.service.address_service.AddressService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/address")
public class AddressController {

    private final AddressService addressService;

    public AddressController(AddressService addressService) {
        this.addressService = addressService;
    }

    // Get all divisions (first step)
    @GetMapping("/divisions")
    public List<DivisionDTO> getAllDivisions() {
        return addressService.getAllDivisions();
    }

    // Division -> Districts
    @GetMapping("/districts")
    public List<DistrictDTO> getDistricts(@RequestParam Long divisionId) {
        return addressService.getDistrictsByDivisionId(divisionId);
    }

    // District -> PoliceStations
    @GetMapping("/police-stations")
    public List<PoliceStationDTO> getPoliceStations(@RequestParam Long districtId) {
        return addressService.getPoliceStationsByDistrictId(districtId);
    }

    // PoliceStation -> PostOffices
    @GetMapping("/post-offices")
    public List<PostOfficeDTO> getPostOffices(@RequestParam Long policeStationId) {
        return addressService.getPostOfficesByPoliceStationId(policeStationId);
    }

    // PostOffice -> Villages
    @GetMapping("/villages")
    public List<VillageDTO> getVillages(@RequestParam Long postOfficeId) {
        return addressService.getVillagesByPostOfficeId(postOfficeId);
    }
}
