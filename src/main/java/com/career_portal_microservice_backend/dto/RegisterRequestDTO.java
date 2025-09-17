package com.career_portal_microservice_backend.dto;

import lombok.Data;

//=============19.6.25 start===============
@Data
public class RegisterRequestDTO {
    private String email;     // if needed, or remove
    private String username;
    private String password;

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
//=============19.6.25 end===============
