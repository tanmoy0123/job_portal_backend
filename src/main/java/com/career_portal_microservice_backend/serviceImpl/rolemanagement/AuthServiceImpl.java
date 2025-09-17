package com.career_portal_microservice_backend.serviceImpl.rolemanagement;

import com.career_portal_microservice_backend.dto.RegisterRequestDTO;
import com.career_portal_microservice_backend.model.user_details.UserDtls;
import com.career_portal_microservice_backend.repository.UserDtlsRepository;
import com.career_portal_microservice_backend.service.AuthService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

//========= 19.6.25 start =====================
@Service  // This marks the class as a Spring service, so it can be auto-detected and used
public class AuthServiceImpl implements AuthService {

    // These two are needed to save user and encrypt password
    private final UserDtlsRepository userDtlsRepository;  // For saving and checking users from the database
    private final BCryptPasswordEncoder passwordEncoder;  // For encrypting (hashing) the password safely

    // Constructor to pass the repository and encoder when creating this service
    public AuthServiceImpl(UserDtlsRepository userDtlsRepository, BCryptPasswordEncoder passwordEncoder) {
        this.userDtlsRepository = userDtlsRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Main method to register a new user
    @Override
    public String register(RegisterRequestDTO request) {

        // First check if the username already exists in the database
        if (userDtlsRepository.findByUsername(request.getUsername()).isPresent()) {
            return "Username already exists!";
        }

        // If username is new, create a new user object
        UserDtls user = new UserDtls();

        // Set user's information from the request (coming from frontend)
        user.setEmail(request.getEmail());               // Set email
        user.setUsername(request.getUsername());         // Set username

        // Encrypt (hash) the password before saving for security
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        user.setRole("ROLE_USER");   // By default, set role as normal user
        user.setActiveStatus(1);     // Set account as active (1 means active)

        // Save the new user to the database
        userDtlsRepository.save(user);

        // Return success message
        return "Registration successful";
    }
}
