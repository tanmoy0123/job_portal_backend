package com.career_portal_microservice_backend.dto.medicaldto;

import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

@Data
public class MedicalDto {
    private Long id;
    private String diagnosisLevel;
    private String testCenter;
    private MultipartFile documentPath;
    private String referID;
    private Integer employeeId;
    private Integer medicalStatus;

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

    public MultipartFile getDocumentPath() {
        return documentPath;
    }

    public void setDocumentPath(MultipartFile documentPath) {
        this.documentPath = documentPath;
    }

    public String getReferID() {
        return referID;
    }

    public void setReferID(String referID) {
        this.referID = referID;
    }

    public Integer getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Integer employeeId) {
        this.employeeId = employeeId;
    }

    public Integer getMedicalStatus() {
        return medicalStatus;
    }

    public void setMedicalStatus(Integer medicalStatus) {
        this.medicalStatus = medicalStatus;
    }
}
