package com.career_portal_microservice_backend.repository.employee;

import com.career_portal_microservice_backend.model.employee.EmployeeBasicInformation;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;


public interface EmployeeBasicInformationRepository extends JpaRepository<EmployeeBasicInformation, Integer> {


    @Query("SELECT MAX(e.careerId) FROM EmployeeBasicInformation e")
    Integer findMaxCareerId();

    EmployeeBasicInformation findByCareerId(Integer careerId);

    Integer countByActiveStatus(Integer activeStatus);

    @Query("SELECT e.designation, COUNT(e) FROM EmployeeBasicInformation e WHERE e.activeStatus = 1 GROUP BY e.designation ORDER BY COUNT(e) DESC")
    List<Object[]> topDesignations(Pageable pageable);

    List<EmployeeBasicInformation> findEmployeeBasicInformationByActiveStatus(Integer activeStatus);

}

