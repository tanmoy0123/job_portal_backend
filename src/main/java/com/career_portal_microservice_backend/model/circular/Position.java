package com.career_portal_microservice_backend.model.circular;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "position")
public class Position {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String postName;
    private Integer numberOfPost;
    private Integer numberOfExperience;
    private String experienceCategory;


    @ManyToOne
    @JoinColumn(name = "circular_id", referencedColumnName = "id")
    private Circular circular;
}