package com.career_portal_microservice_backend.model.addressLookup;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
public class Village {
    @Id
    @GeneratedValue
    private Long id;
    private String name;

    @ManyToOne
    private PostOffice postOffice;
}