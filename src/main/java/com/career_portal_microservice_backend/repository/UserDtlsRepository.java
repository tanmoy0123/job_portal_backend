package com.career_portal_microservice_backend.repository;

import com.career_portal_microservice_backend.model.employee.EmployeeBasicInformation;
import com.career_portal_microservice_backend.model.user_details.UserDtls;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.User;

import java.util.Optional;

public interface UserDtlsRepository extends JpaRepository<UserDtls, Long> {

    // This method finds a user by their username (like looking for a user by name)
    // It returns an Optional which means it might find the user or might not
    Optional<UserDtls> findByUsername(String username);

    Optional<UserDtls> findByEmail(String email);
}
