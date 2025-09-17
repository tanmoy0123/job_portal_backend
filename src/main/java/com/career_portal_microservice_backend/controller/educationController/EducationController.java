package com.career_portal_microservice_backend.controller.educationController;

import com.career_portal_microservice_backend.dto.educationLookup.EducationLookupDTO;
import com.career_portal_microservice_backend.dto.educationLookup.UniversityLookupDTO;
import com.career_portal_microservice_backend.service.education_service.EducationService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Stream;

@RestController
@RequestMapping("/api")
@Slf4j
public class EducationController {

    private final EducationService educationService;

    public EducationController(EducationService educationService) {
        this.educationService = educationService;
    }

    @GetMapping("/level-of-education")
    public ResponseEntity<List<String>> getLevelOfEducation() {
        return ResponseEntity.ok(educationService.getAllEducation().stream()
                .map(EducationLookupDTO::getLevelOfEducation)
                .distinct()
                .toList()
        );
    }

    @GetMapping("/exam-titles")
    public ResponseEntity<List<String>> getExamTitles(
            @RequestParam(required = false) String educationLevel
    ) {
        return ResponseEntity.ok(educationService.getAllEducationByLevelOfEducation(educationLevel).stream()
                .map(EducationLookupDTO::getExamTitle)
                .distinct()
                .toList()
        );
    }



    @GetMapping("/board")
    public ResponseEntity<List<String>> getAllBoard(){
        return ResponseEntity.ok(educationService.getAllUniversity().stream()
                .map(UniversityLookupDTO::getBoardName)
                .distinct()
                .toList()
        );
    }

    @GetMapping("/university")
    public ResponseEntity<List<String>> getAllUnivesity(){
        return ResponseEntity.ok(educationService.getAllUniversity().stream()
                .map(UniversityLookupDTO::getUniversityName)
                .distinct()
                .toList()
        );
    }


    @GetMapping("/school")
    public ResponseEntity<List<String>> getBoardWiseSchool(
            @RequestParam String board
    ){

        return ResponseEntity.ok(educationService.getBoardWiseSchool(board).stream()
//                .flatMap(u -> Stream.of(u.getSchoolName(), u.getUniversityName()))
                .map(UniversityLookupDTO::getSchoolName)
                .distinct()
                .toList()
        );
    }


    @GetMapping("/college")
    public ResponseEntity<List<String>> getBoardWiseCollege(
            @RequestParam String board
    ){
        return ResponseEntity.ok(educationService.getBoardWiseCollege(board).stream()
//                .flatMap(u -> Stream.of(u.getSchoolName(), u.getUniversityName()))
                .map(UniversityLookupDTO::getCollegeName)
                .distinct()
                .toList()
        );
    }
}