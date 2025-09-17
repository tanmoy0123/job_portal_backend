package com.career_portal_microservice_backend.service.education_service;

import com.career_portal_microservice_backend.dto.educationLookup.EducationLookupDTO;
import com.career_portal_microservice_backend.dto.educationLookup.UniversityLookupDTO;
import org.springframework.stereotype.Service;

import java.util.List;


public interface EducationService {

    List<EducationLookupDTO>  getAllEducation();

    List<EducationLookupDTO>  getAllEducationByLevelOfEducation(String levelOfEducation);

    List<UniversityLookupDTO>   getAllUniversity();

    List<UniversityLookupDTO> getBoardWiseSchool(String board);

    List<UniversityLookupDTO> getBoardWiseCollege(String board);
}