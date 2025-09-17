package com.career_portal_microservice_backend.repository.policeclearance;

import com.career_portal_microservice_backend.model.employee.EmployeeBasicInformation;
import com.career_portal_microservice_backend.model.policeclearance.PoliceClearance;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface PoliceClearenceRepository extends JpaRepository<PoliceClearance, Integer> {
    boolean existsByReferID(String refId);
    void deleteByEmployeeBasicInformation(EmployeeBasicInformation employeeBasicInformation);
    List<PoliceClearance> findByEmployeeBasicInformation_CareerId(Integer careerId);
    List<PoliceClearance> findByEmployeeBasicInformationAndPoliceClearanceStatus(EmployeeBasicInformation employeeId, Integer policeClearanceStatus);
    List<PoliceClearance> findByEmployeeBasicInformation(EmployeeBasicInformation employeeBasicInformation);

}

