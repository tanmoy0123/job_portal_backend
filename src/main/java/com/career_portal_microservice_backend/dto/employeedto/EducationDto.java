package com.career_portal_microservice_backend.dto.employeedto;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.web.multipart.MultipartFile;


@Data
@NoArgsConstructor
public class EducationDto {
    private Long id;
    private String levelOfEducation;
    private String examDegreeTitle;
    private String boardUniversity;
    private String documentPath;
    private String schoolCollege;
    private String passingYear;
    private String groupName;
    private String resultType;
    private String marks;
    private String division;
    private String gpa;
    private String cgpa;
    private String rollNo;
    private String regNo;
    private Integer employeeId; // to associate with EmployeeBasicInformation

    private transient MultipartFile uploadEducationFile;

}
