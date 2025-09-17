package com.career_portal_microservice_backend.serviceImpl.education_service_impl;

import com.career_portal_microservice_backend.dto.educationLookup.EducationLookupDTO;
import com.career_portal_microservice_backend.dto.educationLookup.UniversityLookupDTO;

import com.career_portal_microservice_backend.model.educationLookup.EducationLookUp;
import com.career_portal_microservice_backend.model.educationLookup.UniversityLookup;
import com.career_portal_microservice_backend.repository.educationLookup.EducationLookupRepository;
import com.career_portal_microservice_backend.repository.educationLookup.UniversityLookupRepository;
import com.career_portal_microservice_backend.service.education_service.EducationService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EducationServiceImplement implements EducationService {

    private final EducationLookupRepository educationLookupRepository;
    private final UniversityLookupRepository universityLookupRepository;
    private final ModelMapper modelMapper;

    public EducationServiceImplement(EducationLookupRepository educationLookupRepository, UniversityLookupRepository universityLookupRepository, ModelMapper modelMapper) {
        this.educationLookupRepository = educationLookupRepository;
        this.universityLookupRepository = universityLookupRepository;
        this.modelMapper = modelMapper;
    }


    @Override
    public List<EducationLookupDTO> getAllEducation() {

        List<EducationLookUp> educationLookUps= educationLookupRepository.findAll();
        return educationLookUps.stream()
                .map(education -> modelMapper.map(education, EducationLookupDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<EducationLookupDTO> getAllEducationByLevelOfEducation(String levelOfEducation) {
        List<EducationLookUp> educationLookUps= educationLookupRepository.findByLevelOfEducation(levelOfEducation);
        return educationLookUps.stream()
                .map(education -> modelMapper.map(education, EducationLookupDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<UniversityLookupDTO> getAllUniversity() {
        List<UniversityLookup> universities = universityLookupRepository.findAll();

        return universities.stream()
                .map(university -> modelMapper.map(university, UniversityLookupDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<UniversityLookupDTO> getBoardWiseSchool(String board) {
        List<UniversityLookup> universities = universityLookupRepository.findByBoardName(board);

        return universities.stream()
                .map(university -> modelMapper.map(university, UniversityLookupDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<UniversityLookupDTO> getBoardWiseCollege(String board) {
        List<UniversityLookup> universities = universityLookupRepository.findByBoardName(board);

        return universities.stream()
                .map(university -> modelMapper.map(university, UniversityLookupDTO.class))
                .collect(Collectors.toList());
    }
}