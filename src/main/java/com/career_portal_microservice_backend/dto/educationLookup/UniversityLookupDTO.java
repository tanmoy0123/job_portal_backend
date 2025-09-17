package com.career_portal_microservice_backend.dto.educationLookup;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UniversityLookupDTO {
    private Long id;
    private String universityName;
    private String universityCode;
    private String boardName;
    private String boardCode;
    private String instName;
    private String instCode;
    private String schoolName;
    private String schoolCode;
    private String collegeName;
    private String collegeCode;
}