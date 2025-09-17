package com.career_portal_microservice_backend.dto.addressLookup;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class DivisionDTO {
    private Long id;
    private String name;

    public DivisionDTO(Long id, String name) {
        this.id = id;
        this.name = name;
    }
}
