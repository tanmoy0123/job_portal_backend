package com.career_portal_microservice_backend.model.employee;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@Entity
@Table(name = "address")
public class Address {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Fields for Permanent Address Details


    @Column(name = "prm_div")
    private String prmDiv;

    @Column(name = "prm_dist")
    private String prmDist;

    @Column(name = "prm_ps")
    private String prmPS;

    @Column(name = "prm_po")
    private String prmPO;

    @Column(name = "prm_vill")
    private String prmVill;

    @Column(name = "prm_addr")
    private String prmAddr;

    // Fields for Present Address Details


    @Column(name = "prs_div")
    private String prsDiv;

    @Column(name = "prs_dist")
    private String prsDist;

    @Column(name = "prs_ps")
    private String prsPS;

    @Column(name = "prs_po")
    private String prsPO;

    @Column(name = "prs_vill")
    private String prsVill;

    @Column(name = "prs_addr")
    private String prsAddr;

    // Fields for Contact Address Details


    @Column(name = "con_div")
    private String conDiv;

    @Column(name = "con_dist")
    private String conDist;

    @Column(name = "con_ps")
    private String conPS;

    @Column(name = "con_po")
    private String conPO;

    @Column(name = "con_vill")
    private String conVill;

    @Column(name = "con_addr")
    private String conAddr;

    private Integer addressActiveStatus;

    @ManyToOne
    @JoinColumn(name = "career_id", referencedColumnName = "career_id") //
    private EmployeeBasicInformation employeeBasicInformation;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }


    public String getPrmDiv() {
        return prmDiv;
    }

    public void setPrmDiv(String prmDiv) {
        this.prmDiv = prmDiv;
    }

    public String getPrmDist() {
        return prmDist;
    }

    public void setPrmDist(String prmDist) {
        this.prmDist = prmDist;
    }

    public String getPrmPS() {
        return prmPS;
    }

    public void setPrmPS(String prmPS) {
        this.prmPS = prmPS;
    }

    public String getPrmPO() {
        return prmPO;
    }

    public void setPrmPO(String prmPO) {
        this.prmPO = prmPO;
    }

    public String getPrmVill() {
        return prmVill;
    }

    public void setPrmVill(String prmVill) {
        this.prmVill = prmVill;
    }

    public String getPrmAddr() {
        return prmAddr;
    }

    public void setPrmAddr(String prmAddr) {
        this.prmAddr = prmAddr;
    }



    public String getPrsDiv() {
        return prsDiv;
    }

    public void setPrsDiv(String prsDiv) {
        this.prsDiv = prsDiv;
    }

    public String getPrsDist() {
        return prsDist;
    }

    public void setPrsDist(String prsDist) {
        this.prsDist = prsDist;
    }

    public String getPrsPS() {
        return prsPS;
    }

    public void setPrsPS(String prsPS) {
        this.prsPS = prsPS;
    }

    public String getPrsPO() {
        return prsPO;
    }

    public void setPrsPO(String prsPO) {
        this.prsPO = prsPO;
    }

    public String getPrsVill() {
        return prsVill;
    }

    public void setPrsVill(String prsVill) {
        this.prsVill = prsVill;
    }

    public String getPrsAddr() {
        return prsAddr;
    }

    public void setPrsAddr(String prsAddr) {
        this.prsAddr = prsAddr;
    }



    public String getConDiv() {
        return conDiv;
    }

    public void setConDiv(String conDiv) {
        this.conDiv = conDiv;
    }

    public String getConDist() {
        return conDist;
    }

    public void setConDist(String conDist) {
        this.conDist = conDist;
    }

    public String getConPS() {
        return conPS;
    }

    public void setConPS(String conPS) {
        this.conPS = conPS;
    }

    public String getConPO() {
        return conPO;
    }

    public void setConPO(String conPO) {
        this.conPO = conPO;
    }

    public String getConVill() {
        return conVill;
    }

    public void setConVill(String conVill) {
        this.conVill = conVill;
    }

    public String getConAddr() {
        return conAddr;
    }

    public void setConAddr(String conAddr) {
        this.conAddr = conAddr;
    }

    public Integer getAddressActiveStatus() {
        return addressActiveStatus;
    }

    public void setAddressActiveStatus(Integer addressActiveStatus) {
        this.addressActiveStatus = addressActiveStatus;
    }

    public EmployeeBasicInformation getEmployeeBasicInformation() {
        return employeeBasicInformation;
    }

    public void setEmployeeBasicInformation(EmployeeBasicInformation employeeBasicInformation) {
        this.employeeBasicInformation = employeeBasicInformation;
    }
}