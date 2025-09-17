package com.career_portal_microservice_backend.repository.employee;

import com.career_portal_microservice_backend.model.employee.Address;
import com.career_portal_microservice_backend.model.employee.EmployeeBasicInformation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AddressRepository extends JpaRepository<Address, Long> {
    void deleteByEmployeeBasicInformation(EmployeeBasicInformation employeeBasicInformation);
    List<Address> findByEmployeeBasicInformation(EmployeeBasicInformation employeeBasicInformation);

}
