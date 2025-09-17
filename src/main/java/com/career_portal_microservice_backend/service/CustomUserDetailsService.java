package com.career_portal_microservice_backend.service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

public interface CustomUserDetailsService {
    UserDetails loadUserByUsername(String username) throws UsernameNotFoundException;
}



/*
package com.career_portal_microservice_backend.service;

import com.career_portal_microservice_backend.model.user_details.UserDtls;
import com.career_portal_microservice_backend.repository.UserDtlsRepository;
import jakarta.transaction.Transactional;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service  // This tells Spring this class is a service that can be used by other parts of the app
public class CustomUserDetailsService implements UserDetailsService {

    private final UserDtlsRepository userDtlsRepository;

    // Constructor to get the user details repository (like a helper to get user info from DB)
    public CustomUserDetailsService(UserDtlsRepository userDtlsRepository) {
        this.userDtlsRepository = userDtlsRepository;
    }

    // This method is called by Spring Security when someone tries to log in
    @Override
    @Transactional  // Makes sure the DB operation is done safely and fully
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // Look for the user in the database by username
        UserDtls user = userDtlsRepository.findByUsername(username)
                // If no user found, throw error "User not found"
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        // Return a Spring Security User object with username, password, active status, and role info
        return new org.springframework.security.core.userdetails.User(
                user.getUsername(),         // User's username
                user.getPassword(),         // User's password (encrypted)
                user.getActiveStatus() == 1,           // Is the user account active?
                true,                      // Account is not expired
                true,                      // Credentials are not expired
                true,                      // Account is not locked
                Collections.singletonList( // User's role(s), like ROLE_ADMIN or ROLE_USER
                        new SimpleGrantedAuthority(user.getRole()))
        );
    }
}
*/
