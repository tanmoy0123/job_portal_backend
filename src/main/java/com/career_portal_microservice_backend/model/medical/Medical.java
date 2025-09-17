package com.career_portal_microservice_backend.model.medical;

import com.career_portal_microservice_backend.model.employee.EmployeeBasicInformation;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@Entity
@Table(name = "medical_information")
public class Medical {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String diagnosisLevel;
    private String testCenter;
    private String referID;
    private Integer medicalStatus;

    private String documentPath; // Path to the stored document

    @ManyToOne
    @JoinColumn(name = "career_id", referencedColumnName = "career_id")
    private EmployeeBasicInformation employeeBasicInformation;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDiagnosisLevel() {
        return diagnosisLevel;
    }

    public void setDiagnosisLevel(String diagnosisLevel) {
        this.diagnosisLevel = diagnosisLevel;
    }

    public String getTestCenter() {
        return testCenter;
    }

    public void setTestCenter(String testCenter) {
        this.testCenter = testCenter;
    }

    public String getReferID() {
        return referID;
    }

    public void setReferID(String referID) {
        this.referID = referID;
    }

    public Integer getMedicalStatus() {
        return medicalStatus;
    }

    public void setMedicalStatus(Integer medicalStatus) {
        this.medicalStatus = medicalStatus;
    }

    public String getDocumentPath() {
        return documentPath;
    }

    public void setDocumentPath(String documentPath) {
        this.documentPath = documentPath;
    }

    public EmployeeBasicInformation getEmployeeBasicInformation() {
        return employeeBasicInformation;
    }

    public void setEmployeeBasicInformation(EmployeeBasicInformation employeeBasicInformation) {
        this.employeeBasicInformation = employeeBasicInformation;
    }
}
