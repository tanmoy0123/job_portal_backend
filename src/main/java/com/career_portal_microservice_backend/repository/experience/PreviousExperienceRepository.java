package com.career_portal_microservice_backend.repository.experience;

import com.career_portal_microservice_backend.model.employee.EmployeeBasicInformation;
import com.career_portal_microservice_backend.model.experience.PreviousExperience;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface PreviousExperienceRepository extends JpaRepository<PreviousExperience, Long> {
    void deleteByEmployeeBasicInformation(EmployeeBasicInformation employeeBasicInformation);
    List<PreviousExperience> findByEmployeeBasicInformation(EmployeeBasicInformation employeeBasicInformation);

}
