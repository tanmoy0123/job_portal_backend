package com.career_portal_microservice_backend.dto.employeedto;

import jakarta.persistence.Column;
import jakarta.persistence.Lob;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

@Data
public class ContactInformationDto {
    private Long id;
    private String idType;
    private String refId;
    private String issDate;
    private String issCountry;
    private String issPlace;
    private String expDate;
    private String email;
    private String busnEmail;
    private String phNum;
    private String altphNum;
    private String smediaLink;

    @Lob
    @Column(name = "ref_docs")
    private byte[] refDocs;

    private String refDocsBase64;

    private transient MultipartFile refDocsFile;

    private EmployeeBasicInformationDto employeeBasicInformation;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getIdType() {
        return idType;
    }

    public void setIdType(String idType) {
        this.idType = idType;
    }

    public String getRefId() {
        return refId;
    }

    public void setRefId(String refId) {
        this.refId = refId;
    }

    public String getIssDate() {
        return issDate;
    }

    public void setIssDate(String issDate) {
        this.issDate = issDate;
    }

    public String getIssCountry() {
        return issCountry;
    }

    public void setIssCountry(String issCountry) {
        this.issCountry = issCountry;
    }

    public String getIssPlace() {
        return issPlace;
    }

    public void setIssPlace(String issPlace) {
        this.issPlace = issPlace;
    }

    public String getExpDate() {
        return expDate;
    }

    public void setExpDate(String expDate) {
        this.expDate = expDate;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getBusnEmail() {
        return busnEmail;
    }

    public void setBusnEmail(String busnEmail) {
        this.busnEmail = busnEmail;
    }

    public String getPhNum() {
        return phNum;
    }

    public void setPhNum(String phNum) {
        this.phNum = phNum;
    }

    public String getAltphNum() {
        return altphNum;
    }

    public void setAltphNum(String altphNum) {
        this.altphNum = altphNum;
    }

    public String getSmediaLink() {
        return smediaLink;
    }

    public void setSmediaLink(String smediaLink) {
        this.smediaLink = smediaLink;
    }

    public byte[] getRefDocs() {
        return refDocs;
    }

    public void setRefDocs(byte[] refDocs) {
        this.refDocs = refDocs;
    }

    public String getRefDocsBase64() {
        return refDocsBase64;
    }

    public void setRefDocsBase64(String refDocsBase64) {
        this.refDocsBase64 = refDocsBase64;
    }

    public MultipartFile getRefDocsFile() {
        return refDocsFile;
    }

    public void setRefDocsFile(MultipartFile refDocsFile) {
        this.refDocsFile = refDocsFile;
    }

    public EmployeeBasicInformationDto getEmployeeBasicInformation() {
        return employeeBasicInformation;
    }

    public void setEmployeeBasicInformation(EmployeeBasicInformationDto employeeBasicInformation) {
        this.employeeBasicInformation = employeeBasicInformation;
    }
}