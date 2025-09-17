package com.career_portal_microservice_backend.dto.employeedto;

import lombok.Data;

@Data
public class AddressDto {
    private Long id;
    private String prmVill, prmAddr, prmDist, prmPS, prmPO, prmDiv;
    private String prsVill, prsAddr, prsDist, prsPS, prsPO, prsDiv;
    private String conVill, conAddr, conDist, conPS, conPO, conDiv;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getPrmDiv() {
        return prmDiv;
    }

    public void setPrmDiv(String prmDiv) {
        this.prmDiv = prmDiv;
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

    public String getPrsDiv() {
        return prsDiv;
    }

    public void setPrsDiv(String prsDiv) {
        this.prsDiv = prsDiv;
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

    public String getConDiv() {
        return conDiv;
    }

    public void setConDiv(String conDiv) {
        this.conDiv = conDiv;
    }
}