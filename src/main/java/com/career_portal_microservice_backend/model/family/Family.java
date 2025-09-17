package com.career_portal_microservice_backend.model.family;

import com.career_portal_microservice_backend.model.employee.EmployeeBasicInformation;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@Entity
@Table(name = "family_information")
public class Family {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String relationType;
    private String relationCode;
    private String refId;
    private String name;
    private String gender;
    private Integer age;
    private String dateOfBirth;
    private Integer alive;
    private String brcPath;
    private String nidPath;
    private String marrigeCertificatePath;
    private Integer familyStatus;

    @ManyToOne
    @JoinColumn(name = "career_id", referencedColumnName = "career_id")
    private EmployeeBasicInformation employeeBasicInformation;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getRefId() {
        return refId;
    }

    public void setRefId(String refId) {
        this.refId = refId;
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

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public Integer getAlive() {
        return alive;
    }

    public void setAlive(Integer alive) {
        this.alive = alive;
    }

    public String getBrcPath() {
        return brcPath;
    }

    public void setBrcPath(String brcPath) {
        this.brcPath = brcPath;
    }

    public String getNidPath() {
        return nidPath;
    }

    public void setNidPath(String nidPath) {
        this.nidPath = nidPath;
    }

    public String getMarrigeCertificatePath() {
        return marrigeCertificatePath;
    }

    public void setMarrigeCertificatePath(String marrigeCertificatePath) {
        this.marrigeCertificatePath = marrigeCertificatePath;
    }

    public Integer getFamilyStatus() {
        return familyStatus;
    }

    public void setFamilyStatus(Integer familyStatus) {
        this.familyStatus = familyStatus;
    }

    public EmployeeBasicInformation getEmployeeBasicInformation() {
        return employeeBasicInformation;
    }

    public void setEmployeeBasicInformation(EmployeeBasicInformation employeeBasicInformation) {
        this.employeeBasicInformation = employeeBasicInformation;
    }
}
