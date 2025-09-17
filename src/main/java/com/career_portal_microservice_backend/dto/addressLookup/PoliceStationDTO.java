package com.career_portal_microservice_backend.dto.addressLookup;

import lombok.Data;

@Data
public class PoliceStationDTO {
    private Long id;
    private String name;

    public PoliceStationDTO(Long id, String name) {
        this.id = id;
        this.name = name;
    }
}