package com.career_portal_microservice_backend.model.education;

import com.career_portal_microservice_backend.model.employee.EmployeeBasicInformation;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@Entity
@Table(name = "education")
public class Education {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String levelOfEducation; // Matches the levelOfEducation dropdown
    private String examDegreeTitle; // Matches the examDegreeTitle dropdown

    private String boardUniversity; // Matches the Board/University field

    private String documentPath; // For document file uploads
    private String schoolCollege; // For School Coll

    //06-02-2025
    private String passingYear; // Matches the Passing Year field
    private String groupName; // Matches the Group Name field
    private String resultType; // Matches the Result Type field
    private String marks; // Matches the marks field
    private String gpa; // Matches the gpa field
    private String cgpa; // Matches the cgpa field
    private String division;

    private String rollNo;
    private String regNo;

    private Integer eduActiveStatus;


    @ManyToOne
    @JoinColumn(name = "career_id", referencedColumnName = "career_id") // Adjusted to map correctly with the Employee ID
    private EmployeeBasicInformation employeeBasicInformation;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLevelOfEducation() {
        return levelOfEducation;
    }

    public void setLevelOfEducation(String levelOfEducation) {
        this.levelOfEducation = levelOfEducation;
    }

    public String getExamDegreeTitle() {
        return examDegreeTitle;
    }

    public void setExamDegreeTitle(String examDegreeTitle) {
        this.examDegreeTitle = examDegreeTitle;
    }

    public String getBoardUniversity() {
        return boardUniversity;
    }

    public void setBoardUniversity(String boardUniversity) {
        this.boardUniversity = boardUniversity;
    }

    public String getDocumentPath() {
        return documentPath;
    }

    public void setDocumentPath(String documentPath) {
        this.documentPath = documentPath;
    }

    public String getSchoolCollege() {
        return schoolCollege;
    }

    public void setSchoolCollege(String schoolCollege) {
        this.schoolCollege = schoolCollege;
    }

    public String getPassingYear() {
        return passingYear;
    }

    public void setPassingYear(String passingYear) {
        this.passingYear = passingYear;
    }

    public String getGroupName() {
        return groupName;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    public String getResultType() {
        return resultType;
    }

    public void setResultType(String resultType) {
        this.resultType = resultType;
    }

    public String getMarks() {
        return marks;
    }

    public void setMarks(String marks) {
        this.marks = marks;
    }

    public String getGpa() {
        return gpa;
    }

    public void setGpa(String gpa) {
        this.gpa = gpa;
    }

    public String getCgpa() {
        return cgpa;
    }

    public void setCgpa(String cgpa) {
        this.cgpa = cgpa;
    }

    public String getDivision() {
        return division;
    }

    public void setDivision(String division) {
        this.division = division;
    }

    public String getRollNo() {
        return rollNo;
    }

    public void setRollNo(String rollNo) {
        this.rollNo = rollNo;
    }

    public String getRegNo() {
        return regNo;
    }

    public void setRegNo(String regNo) {
        this.regNo = regNo;
    }

    public Integer getEduActiveStatus() {
        return eduActiveStatus;
    }

    public void setEduActiveStatus(Integer eduActiveStatus) {
        this.eduActiveStatus = eduActiveStatus;
    }

    public EmployeeBasicInformation getEmployeeBasicInformation() {
        return employeeBasicInformation;
    }

    public void setEmployeeBasicInformation(EmployeeBasicInformation employeeBasicInformation) {
        this.employeeBasicInformation = employeeBasicInformation;
    }
}

