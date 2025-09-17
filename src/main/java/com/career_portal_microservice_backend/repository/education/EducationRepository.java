package com.career_portal_microservice_backend.repository.education;

import com.career_portal_microservice_backend.model.education.Education;
import com.career_portal_microservice_backend.model.employee.EmployeeBasicInformation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface EducationRepository extends JpaRepository<Education, Long> {

    void deleteByEmployeeBasicInformation(EmployeeBasicInformation employeeBasicInformation);
    List<Education> findByEmployeeBasicInformation(EmployeeBasicInformation employeeBasicInformation);

}

