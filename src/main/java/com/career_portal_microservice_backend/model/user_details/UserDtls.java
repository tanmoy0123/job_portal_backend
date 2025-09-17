package com.career_portal_microservice_backend.model.user_details;

import com.career_portal_microservice_backend.model.employee.EmployeeBasicInformation;
import jakarta.persistence.*;

@Entity  // This class is a table in the database
@Table(name = "users_dtls")  // Table name is "users_dtls"
public class UserDtls {

    @Id  // This field is the primary key (unique id)
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // It will auto-increment itself
    private Long id;

    //=============19.6.25 start===============
    @Column(unique = true)
    private String email;
    //=============19.6.25 end=================

    private String username;  // User's login name

    private String password;  // User's password (should be saved safely)

    private String role;  // User's role, like "ROLE_USER" or "ROLE_ADMIN"

    //=============19.6.25 start===============
    private Integer activeStatus;  // Is this user account active? 1 means yes, 0 means no
    //=============19.6.25 end===============

    private boolean profileFilled;

    /*
        @OneToOne
        @JoinColumn(name = "employee_id", referencedColumnName = "employee_id") // foreign key
        private EmployeeBasicInformation employeeBasicInformation;
    */
    @OneToOne
    @JoinColumn(name = "career_id", referencedColumnName = "career_id") // foreign key
    private EmployeeBasicInformation employeeBasicInformation;


    // Empty constructor needed by Java
    public UserDtls() {
    }

    // Constructor to create a user with all details

    public UserDtls(Long id, String email, String username, String password, String role, Integer activeStatus, boolean profileFilled, EmployeeBasicInformation employeeBasicInformation) {
        this.id = id;
        this.email = email;
        this.username = username;
        this.password = password;
        this.role = role;
        this.activeStatus = activeStatus;
        this.profileFilled = profileFilled;
        this.employeeBasicInformation = employeeBasicInformation;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public Integer getActiveStatus() {
        return activeStatus;
    }

    public void setActiveStatus(Integer activeStatus) {
        this.activeStatus = activeStatus;
    }

    public EmployeeBasicInformation getEmployeeBasicInformation() {
        return employeeBasicInformation;
    }

    public void setEmployeeBasicInformation(EmployeeBasicInformation employeeBasicInformation) {
        this.employeeBasicInformation = employeeBasicInformation;
    }

    public boolean isProfileFilled() {
        return profileFilled;
    }

    public void setProfileFilled(boolean profileFilled) {
        this.profileFilled = profileFilled;
    }
}
