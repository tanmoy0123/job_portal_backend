package com.career_portal_microservice_backend.dto.familydto;

import lombok.Data;


@Data
public class FamilyDto {
    private Long id;
    private String name;
    private String gender;
    private String dateOfBirth;
    private String relationType;
    private String relationCode;
    private Integer alive;
    private Integer age;
    private String brcPath;
    private String marrigeCertificatePath;
    private String nidPath;
    private String refId;
    private Integer employeeId;
    private Integer familyStatus;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getRelationType() {
        return relationType;
    }

    public void setRelationType(String relationType) {
        this.relationType = relationType;
    }

    public String getRelationCode() {
        return relationCode;
    }

    public void setRelationCode(String relationCode) {
        this.relationCode = relationCode;
    }

    public Integer getAlive() {
        return alive;
    }

    public void setAlive(Integer alive) {
        this.alive = alive;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getBrcPath() {
        return brcPath;
    }

    public void setBrcPath(String brcPath) {
        this.brcPath = brcPath;
    }

    public String getMarrigeCertificatePath() {
        return marrigeCertificatePath;
    }

    public void setMarrigeCertificatePath(String marrigeCertificatePath) {
        this.marrigeCertificatePath = marrigeCertificatePath;
    }

    public String getNidPath() {
        return nidPath;
    }

    public void setNidPath(String nidPath) {
        this.nidPath = nidPath;
    }

    public String getRefId() {
        return refId;
    }

    public void setRefId(String refId) {
        this.refId = refId;
    }

    public Integer getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Integer employeeId) {
        this.employeeId = employeeId;
    }

    public Integer getFamilyStatus() {
        return familyStatus;
    }

    public void setFamilyStatus(Integer familyStatus) {
        this.familyStatus = familyStatus;
    }
}