package com.career_portal_microservice_backend.dto.addressLookup;

import lombok.Data;

@Data
public class VillageDTO {
    private Long id;
    private String name;

    public VillageDTO(Long id, String name) {
        this.id = id;
        this.name = name;
    }
}