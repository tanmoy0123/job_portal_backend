package com.career_portal_microservice_backend.model.addressLookup;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@Entity

public class AddressDivision {
    @Id
@GeneratedValue
private Long id;
    private String name;

    @OneToMany(mappedBy = "addressDivision", cascade = CascadeType.ALL)
    private List<District> districts;
}