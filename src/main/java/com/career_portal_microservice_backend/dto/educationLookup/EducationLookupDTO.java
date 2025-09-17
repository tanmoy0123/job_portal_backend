package com.career_portal_microservice_backend.dto.educationLookup;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class EducationLookupDTO {
    private Long id;
    private String levelOfEducation;
    private String examTitle;
}