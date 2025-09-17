package com.career_portal_microservice_backend.model.addressLookup;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@Entity
public class District {
    @Id
    @GeneratedValue
    private Long id;
    private String name;

    @ManyToOne
    private AddressDivision addressDivision;

    @OneToMany(mappedBy = "district", cascade = CascadeType.ALL)
    private List<PoliceStation> policeStations;
}
