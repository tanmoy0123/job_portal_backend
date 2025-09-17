package com.career_portal_microservice_backend.repository.family;

import com.career_portal_microservice_backend.model.employee.EmployeeBasicInformation;
import com.career_portal_microservice_backend.model.family.Family;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FamilyInformationRepository extends JpaRepository<Family, Long> {

//    List<Family> findByEmpId(String empId);

    boolean existsByRefId(String refID);
    void deleteByEmployeeBasicInformation(EmployeeBasicInformation employeeBasicInformation);
    List<Family> findByEmployeeBasicInformation_CareerId(Integer careerId);
    List<Family> findAll();
    List<Family> findByEmployeeBasicInformationAndFamilyStatus(EmployeeBasicInformation employee, int status);
    List<Family> findByEmployeeBasicInformation(EmployeeBasicInformation employeeBasicInformation);

}
