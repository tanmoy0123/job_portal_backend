package com.career_portal_microservice_backend.model.addressLookup;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@Entity
public class PoliceStation {
    @Id
    @GeneratedValue
    private Long id;
    private String name;

    @ManyToOne
    private District district;

    @OneToMany(mappedBy = "policeStation", cascade = CascadeType.ALL)
    private List<PostOffice> postOffices;
}