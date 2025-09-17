package com.career_portal_microservice_backend.model.employee;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
@Table(name = "contact_information")
public class ContactInformation {

    @Id    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "id_type",nullable = false, length = 50)
    private String idType;
    @Column(name = "reference_id",nullable = false, length = 100)
    private String refId;

    @Column(name = "reference_documents", columnDefinition = "BYTEA")
    private byte[] refDocs;

    @Column(name = "issue_date")
    //@DateTimeFormat(pattern = "yyyy-MM-dd")
    private String issDate;
    @Column(name = "issue_country",nullable = false, length = 50)
    private String issCountry;
    @Column(name = "issue_place",nullable = false, length = 100)
    private String issPlace;
    @Column(name = "expiry_date")
    //@DateTimeFormat(pattern = "yyyy-MM-dd")
    private String expDate;
    @Column(name = "email",nullable = false, length = 100)
    private String email;
    @Column(name = "busn_email",nullable = false, length = 100)//
    private String busnEmail;
    @Column(name = "phone_number",nullable = false, length = 15)
    private String phNum;
    @Column(name = "alternate_phone_number", length = 15)
    private String altphNum;
    @Column(name = "social_media_link", length = 255)
    private String smediaLink;

    private Integer contactActiveStatus;

    @ManyToOne
    @JoinColumn(name = "career_id", referencedColumnName = "career_id") //
    private EmployeeBasicInformation employeeBasicInformation;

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

    public byte[] getRefDocs() {
        return refDocs;
    }

    public void setRefDocs(byte[] refDocs) {
        this.refDocs = refDocs;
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

    public Integer getContactActiveStatus() {
        return contactActiveStatus;
    }

    public void setContactActiveStatus(Integer contactActiveStatus) {
        this.contactActiveStatus = contactActiveStatus;
    }

    public EmployeeBasicInformation getEmployeeBasicInformation() {
        return employeeBasicInformation;
    }

    public void setEmployeeBasicInformation(EmployeeBasicInformation employeeBasicInformation) {
        this.employeeBasicInformation = employeeBasicInformation;
    }
}

