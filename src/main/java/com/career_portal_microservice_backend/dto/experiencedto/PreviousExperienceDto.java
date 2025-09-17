package com.career_portal_microservice_backend.dto.experiencedto;

import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

@Data
public class PreviousExperienceDto {
    private Long id;
    private String companyName;
    private String companyBusiness;
    private String companyBusiness2;
    private String areaDivision;
    private String areaDivision2;
    private String deptFunction;
    private String branchLocation;
    private String areaExpertise;
    private String designation;
    private String jobResponsibilities;
    private String startDate;
    private String endDate;
    private String documentPath;

    private transient MultipartFile documentFile;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getCompanyBusiness() {
        return companyBusiness;
    }

    public void setCompanyBusiness(String companyBusiness) {
        this.companyBusiness = companyBusiness;
    }

    public String getCompanyBusiness2() {
        return companyBusiness2;
    }

    public void setCompanyBusiness2(String companyBusiness2) {
        this.companyBusiness2 = companyBusiness2;
    }

    public String getAreaDivision() {
        return areaDivision;
    }

    public void setAreaDivision(String areaDivision) {
        this.areaDivision = areaDivision;
    }

    public String getDeptFunction() {
        return deptFunction;
    }

    public void setDeptFunction(String deptFunction) {
        this.deptFunction = deptFunction;
    }

    public String getBranchLocation() {
        return branchLocation;
    }

    public void setBranchLocation(String branchLocation) {
        this.branchLocation = branchLocation;
    }

    public String getAreaExpertise() {
        return areaExpertise;
    }

    public void setAreaExpertise(String areaExpertise) {
        this.areaExpertise = areaExpertise;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public String getJobResponsibilities() {
        return jobResponsibilities;
    }

    public void setJobResponsibilities(String jobResponsibilities) {
        this.jobResponsibilities = jobResponsibilities;
    }

    public String getStartDate() {
        return startDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public String getDocumentPath() {
        return documentPath;
    }

    public void setDocumentPath(String documentPath) {
        this.documentPath = documentPath;
    }

    public MultipartFile getDocumentFile() {
        return documentFile;
    }

    public void setDocumentFile(MultipartFile documentFile) {
        this.documentFile = documentFile;
    }

    public String getAreaDivision2() {
        return areaDivision2;
    }

    public void setAreaDivision2(String areaDivision2) {
        this.areaDivision2 = areaDivision2;
    }
}
