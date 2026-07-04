package com.jmd.smart_school.pojo;

import android.net.Uri;
import android.net.http.UrlRequest;

public class StudentPojo {
    private String fullName;
    private String phoneNumber;
    private String aadharNumber;
    private String clas;
    private String address;
    private String status;
    private GuardianPojo guardianPojo;
    private String image;


    public StudentPojo(
            String fullName,
            String phoneNumber,
            String aadharNumber,
            String clas,
            String address,
            String status,
            String image,
            GuardianPojo guardianPojo
    ) {
        this.fullName = fullName;
        this.phoneNumber = phoneNumber;
        this.image = image;
        this.aadharNumber = aadharNumber;
        this.clas = clas;
        this.address = address;
        this.status = status;
        this.guardianPojo = guardianPojo;
    }

    public StudentPojo(
            String fullName,
            String phoneNumber,
            String aadharNumber,
            String clas,
            String address,
            String status,
            String image
    ) {
        this.fullName = fullName;
        this.phoneNumber = phoneNumber;
        this.image = image;
        this.aadharNumber = aadharNumber;
        this.clas = clas;
        this.address = address;
        this.status = status;
    }


    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        status = status;
    }

    public String getImageUri() {
        return image;
    }
    public void setImageUri(String image) {
        this.image = image;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getAadharNumber() {
        return aadharNumber;
    }

    public void setAadharNumber(String aadharNumber) {
        this.aadharNumber = aadharNumber;
    }

    public String getClas() {
        return clas;
    }

    public void setClas(String clas) {
        this.clas = clas;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public GuardianPojo getGuardianPojo() {
        return guardianPojo;
    }

    public void setGuardianPojo(GuardianPojo guardianPojo) {
        this.guardianPojo = guardianPojo;
    }


    @Override
    public String toString() {
        return "StudentPojo{" +
                "fullName='" + fullName + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", aadharNumber='" + aadharNumber + '\'' +
                ", clas='" + clas + '\'' +
                ", address='" + address + '\'' +
                ", guardianPojo=" + guardianPojo +
                '}';
    }
}
