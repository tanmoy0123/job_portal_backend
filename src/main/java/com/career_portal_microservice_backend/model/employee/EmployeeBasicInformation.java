package com.career_portal_microservice_backend.model.employee;

import com.career_portal_microservice_backend.model.education.Education;
import com.career_portal_microservice_backend.model.experience.PreviousExperience;
import com.career_portal_microservice_backend.model.family.Family;
import com.career_portal_microservice_backend.model.medical.Medical;
import com.career_portal_microservice_backend.model.policeclearance.PoliceClearance;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


@Data
@NoArgsConstructor
@Entity
@Table(name = "employee_basic_information")
public class EmployeeBasicInformation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(nullable = false)
    private String firstName;
    @Column(nullable = false)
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

    @Column(name = "career_id", unique = true, nullable = false)
    private Integer careerId;

    //URL for uploaded photo
    private String photoUrl;

    //@Column(name = "CREATED_OR_UPDATED_ON")
    private LocalDateTime createdOrUpdatedOn;

    //@Column(name = "CREATED_OR_UPDATED_BY")
    private String createdOrUpdatedBy;


    @Column(name = "active_status")
    private Integer activeStatus; // Use Integer to directly store 1 or 0

    //@Column(name = "DEACTIVATED_ON")
    private LocalDateTime deactivatedOn;

    //@Column(name = "DEACTIVATED_BY")
    private String deactivatedBy;

    @OneToMany(mappedBy = "employeeBasicInformation", cascade = CascadeType.ALL, orphanRemoval = false)
    private List<ContactInformation> contactInformationList = new ArrayList<>();

    @OneToMany(mappedBy = "employeeBasicInformation", cascade = CascadeType.ALL, orphanRemoval = false)
    private List<Education> educationList = new ArrayList<>();

    @OneToMany(mappedBy = "employeeBasicInformation", cascade = CascadeType.ALL, orphanRemoval = false)
    private List<PreviousExperience> previousExperienceList = new ArrayList<>();

    @OneToMany(mappedBy = "employeeBasicInformation", cascade = CascadeType.ALL, orphanRemoval = false)
    private List<Address> addressList = new ArrayList<>();

    @OneToMany(mappedBy = "employeeBasicInformation", cascade = CascadeType.ALL, orphanRemoval = false)
    private List<Family> familyList;

    @OneToMany(mappedBy = "employeeBasicInformation", cascade = CascadeType.ALL, orphanRemoval = false)
    private List<Medical> medicalList;

    @OneToMany(mappedBy = "employeeBasicInformation", cascade = CascadeType.ALL, orphanRemoval = false)
    private List<PoliceClearance> policeClearanceList;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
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

    public List<ContactInformation> getContactInformationList() {
        return contactInformationList;
    }

    public void setContactInformationList(List<ContactInformation> contactInformationList) {
        this.contactInformationList = contactInformationList;
    }

    public List<Education> getEducationList() {
        return educationList;
    }

    public void setEducationList(List<Education> educationList) {
        this.educationList = educationList;
    }

    public List<PreviousExperience> getPreviousExperienceList() {
        return previousExperienceList;
    }

    public void setPreviousExperienceList(List<PreviousExperience> previousExperienceList) {
        this.previousExperienceList = previousExperienceList;
    }

    public List<Address> getAddressList() {
        return addressList;
    }

    public void setAddressList(List<Address> addressList) {
        this.addressList = addressList;
    }

    public List<Family> getFamilyList() {
        return familyList;
    }

    public void setFamilyList(List<Family> familyList) {
        this.familyList = familyList;
    }

    public List<Medical> getMedicalList() {
        return medicalList;
    }

    public void setMedicalList(List<Medical> medicalList) {
        this.medicalList = medicalList;
    }

    public List<PoliceClearance> getPoliceClearanceList() {
        return policeClearanceList;
    }

    public void setPoliceClearanceList(List<PoliceClearance> policeClearanceList) {
        this.policeClearanceList = policeClearanceList;
    }

    public String getRank() {
        return rank;
    }

    public void setRank(String rank) {
        this.rank = rank;
    }

    public String getInitialBasic() {
        return initialBasic;
    }

    public void setInitialBasic(String initialBasic) {
        this.initialBasic = initialBasic;
    }
}

