package com.jmd.smart_school.pojo;

public class GuardianPojo {
    private String name;
    private String mobileNumber;
    private String guardianAddress;

    public GuardianPojo(String name, String mobileNumber, String guardianAddress) {
        this.name = name;
        this.mobileNumber = mobileNumber;
        this.guardianAddress = guardianAddress;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public String getGuardianAddress() {
        return guardianAddress;
    }

    public void setGuardianAddress(String guardianAddress) {
        this.guardianAddress = guardianAddress;
    }

    @Override
    public String toString() {
        return "GuardianPojo{" +
                "name='" + name + '\'' +
                ", mobileNumber='" + mobileNumber + '\'' +
                ", guardianAddress='" + guardianAddress + '\'' +
                '}';
    }
}
