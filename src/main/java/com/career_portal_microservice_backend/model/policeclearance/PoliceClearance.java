package com.career_portal_microservice_backend.model.policeclearance;

import com.career_portal_microservice_backend.model.employee.EmployeeBasicInformation;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@Entity
@Table(name = "police_clearance")
public class PoliceClearance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String country;
    private String division;
    private String district;
    private String thana;
    private String clearanceDate;
    private String documentPath;
    private String referID;
    private Integer policeClearanceStatus;

    @ManyToOne
    @JoinColumn(name = "career_id", referencedColumnName = "career_id")
    private EmployeeBasicInformation employeeBasicInformation;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getDivision() {
        return division;
    }

    public void setDivision(String division) {
        this.division = division;
    }

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public String getThana() {
        return thana;
    }

    public void setThana(String thana) {
        this.thana = thana;
    }

    public String getClearanceDate() {
        return clearanceDate;
    }

    public void setClearanceDate(String clearanceDate) {
        this.clearanceDate = clearanceDate;
    }

    public String getDocumentPath() {
        return documentPath;
    }

    public void setDocumentPath(String documentPath) {
        this.documentPath = documentPath;
    }

    public String getReferID() {
        return referID;
    }

    public void setReferID(String referID) {
        this.referID = referID;
    }

    public Integer getPoliceClearanceStatus() {
        return policeClearanceStatus;
    }

    public void setPoliceClearanceStatus(Integer policeClearanceStatus) {
        this.policeClearanceStatus = policeClearanceStatus;
    }

    public EmployeeBasicInformation getEmployeeBasicInformation() {
        return employeeBasicInformation;
    }

    public void setEmployeeBasicInformation(EmployeeBasicInformation employeeBasicInformation) {
        this.employeeBasicInformation = employeeBasicInformation;
    }
}
