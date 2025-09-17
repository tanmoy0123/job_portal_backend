package com.career_portal_microservice_backend.service.employeeservice;

import com.career_portal_microservice_backend.dto.employeedto.EmployeeBasicInformationDto;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface EmployeeBasicInformationService {

    EmployeeBasicInformationDto getLoggedInUserEmployeeInfo(String username);

    List<EmployeeBasicInformationDto> getAllEmployeesWithDetails();

    void saveEmployeeBasicInformationDto(
            EmployeeBasicInformationDto employeeDto,
            MultipartFile photo,
            MultipartFile contactInformationRefDocs,
            List<MultipartFile> uploadEducationDocuments,
            List<MultipartFile> uploadExperienceDocuments
    );
    void updateEmployeeBasicInformationDto(EmployeeBasicInformationDto employeeDto,
                                           MultipartFile photo,
                                           MultipartFile contactInformationRefDocs,
                                           List<MultipartFile> uploadEducationDocuments,
                                           List<MultipartFile> uploadExperienceDocuments);

}
