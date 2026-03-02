package com.example.advertisement2025;

import java.time.LocalDate;

public class advertisment {
    private Integer advid,clientid;
    private Float billamount,vatpercrnt;
    private String advtype,isforcheraty;
    private LocalDate deliverydate;


    public advertisment(Integer advid, Integer clientid, Float billamount, Float vatpercrnt, String advtype, String isforcheraty, LocalDate deliverydate) {
        this.advid = advid;
        this.clientid = clientid;
        this.billamount = billamount;
        this.vatpercrnt = vatpercrnt;
        this.advtype = advtype;
        this.isforcheraty = isforcheraty;
        this.deliverydate = deliverydate;
    }

    public Integer getAdvid() {
        return advid;
    }



    public Integer getClientid() {
        return clientid;
    }



    public Float getBillamount() {
        return billamount;
    }

    public void setBillamount(Float billamount) {
        this.billamount = billamount;
    }

    public Float getVatpercrnt() {
        return vatpercrnt;
    }

    public void setVatpercrnt(Float vatpercrnt) {
        this.vatpercrnt = vatpercrnt;
    }

    public String getAdvtype() {
        return advtype;
    }

  

    public String getIsforcheraty() {
        return isforcheraty;
    }

    public void setIsforcheraty(String isforcheraty) {
        this.isforcheraty = isforcheraty;
    }

    public LocalDate getDeliverydate() {
        return deliverydate;
    }

    public void setDeliverydate(LocalDate deliverydate) {
        this.deliverydate = deliverydate;
    }

    @Override
    public String toString() {
        return "advertisment{" +
                "advid=" + advid +
                ", clientid=" + clientid +
                ", billamount=" + billamount +
                ", vatpercrnt=" + vatpercrnt +
                ", advtype='" + advtype + '\'' +
                ", isforcheraty='" + isforcheraty + '\'' +
                ", deliverydate=" + deliverydate +
                '}';
    }
}