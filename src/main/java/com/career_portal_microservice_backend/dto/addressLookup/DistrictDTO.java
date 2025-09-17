package com.career_portal_microservice_backend.dto.addressLookup;

import lombok.Data;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Data
public class DistrictDTO {
    private Long id;
    private String name;

    public DistrictDTO(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    public static void main(String[] args) {
        PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
        System.out.println(passwordEncoder.encode("123456"));
    }
}