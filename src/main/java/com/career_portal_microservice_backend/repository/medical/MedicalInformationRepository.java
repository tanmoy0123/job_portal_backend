package com.career_portal_microservice_backend.repository.medical;

import com.career_portal_microservice_backend.model.employee.EmployeeBasicInformation;
import com.career_portal_microservice_backend.model.medical.Medical;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;



@Repository
public interface MedicalInformationRepository extends JpaRepository<Medical, Long> {
//    List<Medical> findByEmployeeBasicInformation_Id(Long employeeId);
//    boolean existsByReferID(String refId);
    void deleteByEmployeeBasicInformation(EmployeeBasicInformation employeeBasicInformation);
    List<Medical> findByEmployeeBasicInformation_CareerId(Integer careerId);
    List<Medical> findByEmployeeBasicInformationAndMedicalStatus(EmployeeBasicInformation employeeId, Integer medicalStatus);
    List<Medical> findByEmployeeBasicInformation(EmployeeBasicInformation employeeBasicInformation);

}

