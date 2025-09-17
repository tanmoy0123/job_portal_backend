package com.career_portal_microservice_backend.repository.employee;

import com.career_portal_microservice_backend.model.employee.ContactInformation;
import com.career_portal_microservice_backend.model.employee.EmployeeBasicInformation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;



public interface ContactInformationRepository extends JpaRepository<ContactInformation, Long> {
    boolean existsByRefId(String refId);
    boolean existsByEmail(String email);
    boolean existsByBusnEmail(String email);
    boolean existsByPhNum(String phNum);
    boolean existsByAltphNum(String altNum);
    void deleteByEmployeeBasicInformation(EmployeeBasicInformation employeeBasicInformation);
    Optional<ContactInformation> findById(Long id);
    List<ContactInformation> findByEmployeeBasicInformation(EmployeeBasicInformation employeeBasicInformation);
}

