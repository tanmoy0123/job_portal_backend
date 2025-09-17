package com.career_portal_microservice_backend.service;

import com.career_portal_microservice_backend.dto.RegisterRequestDTO;

public interface AuthService {

    String register(RegisterRequestDTO request);
}
