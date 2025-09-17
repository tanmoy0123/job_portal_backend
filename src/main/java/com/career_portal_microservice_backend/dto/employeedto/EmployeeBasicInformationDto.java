package com.career_portal_microservice_backend.dto.employeedto;

import com.career_portal_microservice_backend.dto.experiencedto.PreviousExperienceDto;
import com.career_portal_microservice_backend.dto.familydto.FamilyDto;
import com.career_portal_microservice_backend.dto.medicaldto.MedicalDto;
import com.career_portal_microservice_backend.dto.policeclearancedto.PoliceClearanceDto;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


@Data
public class EmployeeBasicInformationDto {
    private Long id;
    private String firstName;
    private String lastName;
    private String familyName;
    private String fathersName;
    private String mothersName;
    private String dob;
    private String religion;
    private String gender;
    private String bloodGroup;
    private String nationality;
    private String maritalStatus;
    private String jobType;
    private String designation;
    private String rank;
    private String initialBasic;

    private Integer careerId;
    private String photoUrl;
    private LocalDateTime createdOrUpdatedOn;
    private String createdOrUpdatedBy;
    private Integer activeStatus;
    private LocalDateTime deactivatedOn;
    private String deactivatedBy;

    private List<ContactInformationDto> contactInformationList = new ArrayList<>();
    private List<EducationDto> educationList = new ArrayList<>();
    private List<PreviousExperienceDto> previousExperienceList = new ArrayList<>();
    private List<AddressDto> addressList = new ArrayList<>();
    private List<FamilyDto> familyList = new ArrayList<>();
    private List<MedicalDto> medicalList = new ArrayList<>();
    private List<PoliceClearanceDto> policeClearanceList = new ArrayList<>();


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getFamilyName() {
        return familyName;
    }

    public void setFamilyName(String familyName) {
        this.familyName = familyName;
    }

    public String getFathersName() {
        return fathersName;
    }

    public void setFathersName(String fathersName) {
        this.fathersName = fathersName;
    }

    public String getMothersName() {
        return mothersName;
    }

    public void setMothersName(String mothersName) {
        this.mothersName = mothersName;
    }

    public String getDob() {
        return dob;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    public String getReligion() {
        return religion;
    }

    public void setReligion(String religion) {
        this.religion = religion;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public void setBloodGroup(String bloodGroup) {
        this.bloodGroup = bloodGroup;
    }

    public String getNationality() {
        return nationality;
    }

    public void setNationality(String nationality) {
        this.nationality = nationality;
    }

    public String getMaritalStatus() {
        return maritalStatus;
    }

    public void setMaritalStatus(String maritalStatus) {
        this.maritalStatus = maritalStatus;
    }

    public String getJobType() {
        return jobType;
    }

    public void setJobType(String jobType) {
        this.jobType = jobType;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public Integer getCareerId() {
        return careerId;
    }

    public void setCareerId(Integer careerId) {
        this.careerId = careerId;
    }

    public String getPhotoUrl() {
        return photoUrl;
    }

    public void setPhotoUrl(String photoUrl) {
        this.photoUrl = photoUrl;
    }

    public LocalDateTime getCreatedOrUpdatedOn() {
        return createdOrUpdatedOn;
    }

    public void setCreatedOrUpdatedOn(LocalDateTime createdOrUpdatedOn) {
        this.createdOrUpdatedOn = createdOrUpdatedOn;
    }

    public String getCreatedOrUpdatedBy() {
        return createdOrUpdatedBy;
    }

    public void setCreatedOrUpdatedBy(String createdOrUpdatedBy) {
        this.createdOrUpdatedBy = createdOrUpdatedBy;
    }

    public Integer getActiveStatus() {
        return activeStatus;
    }

    public void setActiveStatus(Integer activeStatus) {
        this.activeStatus = activeStatus;
    }

    public LocalDateTime getDeactivatedOn() {
        return deactivatedOn;
    }

    public void setDeactivatedOn(LocalDateTime deactivatedOn) {
        this.deactivatedOn = deactivatedOn;
    }

    public String getDeactivatedBy() {
        return deactivatedBy;
    }

    public void setDeactivatedBy(String deactivatedBy) {
        this.deactivatedBy = deactivatedBy;
    }

    public List<ContactInformationDto> getContactInformationList() {
        return contactInformationList;
    }

    public void setContactInformationList(List<ContactInformationDto> contactInformationList) {
        this.contactInformationList = contactInformationList;
    }

    public List<EducationDto> getEducationList() {
        return educationList;
    }

    public void setEducationList(List<EducationDto> educationList) {
        this.educationList = educationList;
    }

    public List<FamilyDto> getFamilyList() {
        return familyList;
    }

    public void setFamilyList(List<FamilyDto> familyList) {
        this.familyList = familyList;
    }

    public List<MedicalDto> getMedicalList() {
        return medicalList;
    }

    public void setMedicalList(List<MedicalDto> medicalList) {
        this.medicalList = medicalList;
    }

    public List<PreviousExperienceDto> getPreviousExperienceList() {
        return previousExperienceList;
    }

    public void setPreviousExperienceList(List<PreviousExperienceDto> previousExperienceList) {
        this.previousExperienceList = previousExperienceList;
    }

    public List<AddressDto> getAddressList() {
        return addressList;
    }

    public void setAddressList(List<AddressDto> addressList) {
        this.addressList = addressList;
    }

    public List<PoliceClearanceDto> getPoliceClearanceList() {
        return policeClearanceList;
    }

    public void setPoliceClearanceList(List<PoliceClearanceDto> policeClearanceList) {
        this.policeClearanceList = policeClearanceList;
    }
}
