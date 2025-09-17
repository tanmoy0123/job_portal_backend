package com.career_portal_microservice_backend.model.circular;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name ="circular")
public class Circular {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String circularName;
    private String jobType;
    private String circularNumber;
    private String refDocPath;
    private String circularPdfPath;
    private Integer activeStatus;



    @OneToMany(mappedBy = "circular", cascade = CascadeType.ALL,  orphanRemoval = true)
    List<Position>  positions;

}