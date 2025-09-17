package com.career_portal_microservice_backend.model.addressLookup;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@Entity
public class PostOffice {
    @Id
    @GeneratedValue
    private Long id;
    private String name;

    @ManyToOne
    private PoliceStation policeStation;

    @OneToMany(mappedBy = "postOffice", cascade = CascadeType.ALL)
    private List<Village> villages;
}