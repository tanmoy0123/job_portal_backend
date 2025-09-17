package com.career_portal_microservice_backend.controller.employeecontroller;


import com.career_portal_microservice_backend.dto.employeedto.EmployeeBasicInformationDto;
import com.career_portal_microservice_backend.model.employee.EmployeeBasicInformation;
import com.career_portal_microservice_backend.model.user_details.UserDtls;
import com.career_portal_microservice_backend.repository.UserDtlsRepository;
import com.career_portal_microservice_backend.service.employeeservice.EmployeeBasicInformationService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.modelmapper.ModelMapper;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.IOException;
import java.util.List;

@Controller  // Marks this class as a Spring MVC controller
@RequestMapping("/employee")  // Maps requests starting with /employee
public class EmployeeController {

    private final EmployeeBasicInformationService employeeService;

    public EmployeeController(EmployeeBasicInformationService employeeService) {
        this.employeeService = employeeService;
    }

    @ResponseBody
    @GetMapping("")
    public ResponseEntity<?> getLoggedInUserEmployeeInfo(Authentication authentication) {
        String username = authentication.getName();
        EmployeeBasicInformationDto dto = employeeService.getLoggedInUserEmployeeInfo(username);
        System.out.println(dto.toString());
        return ResponseEntity.ok(dto);
    }


    @PostMapping(value = "/save", consumes = {"multipart/form-data"})
    public ResponseEntity<?> saveEmployee(
            @RequestPart("employeeDto") EmployeeBasicInformationDto employeeDto,
            @RequestPart(value = "photo", required = false) MultipartFile photo,
            @RequestPart(value = "contactInformationRefDocs", required = false) MultipartFile contactInformationRefDocs,
            @RequestPart(value = "uploadEducationDocuments", required = false) List<MultipartFile> uploadEducationDocuments,
            @RequestPart(value = "uploadExperienceDocuments", required = false) List<MultipartFile> uploadExperienceDocuments
    ) {
        employeeService.saveEmployeeBasicInformationDto(
                employeeDto,
                photo,
                contactInformationRefDocs,
                uploadEducationDocuments,
                uploadExperienceDocuments
        );
        System.out.println(" employeeDto = " + employeeDto);
        return ResponseEntity.ok("Employee saved successfully.");
    }

    @PutMapping("/update")
    public ResponseEntity<String> updateEmployee(
            @RequestPart("employeeDto") EmployeeBasicInformationDto employeeDto,
            @RequestPart(value = "photo", required = false) MultipartFile photo,
            @RequestPart(value = "contactInformationRefDocs", required = false) MultipartFile contactInformationRefDocs,
            @RequestPart(value = "uploadEducationDocuments", required = false) List<MultipartFile> uploadEducationDocuments,
            @RequestPart(value = "uploadExperienceDocuments", required = false) List<MultipartFile> uploadExperienceDocuments) {

        employeeService.updateEmployeeBasicInformationDto(
                employeeDto,
                photo,
                contactInformationRefDocs,
                uploadEducationDocuments,
                uploadExperienceDocuments
        );

        return ResponseEntity.ok("Employee updated successfully");
    }

    //=== /employee

    @GetMapping("/test/all-employees-json")
    @ResponseBody
    public List<EmployeeBasicInformationDto> getAllEmployeesForTesting() {
        return employeeService.getAllEmployeesWithDetails();
    }


}