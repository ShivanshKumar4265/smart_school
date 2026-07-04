package com.jmd.smart_school.database.entity;

import androidx.room.Entity;
import androidx.room.ColumnInfo;
import androidx.room.PrimaryKey;

@Entity(tableName = "students")
public class StudentEntity {

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    private Long id;

    @ColumnInfo(name = "admission_no")
    private String admissionNo;

    @ColumnInfo(name = "roll_number")
    private String rollNumber;

    @ColumnInfo(name = "class_id")
    private int classId;

    @ColumnInfo(name = "name")
    private String name;

    @ColumnInfo(name = "gender")
    private String gender;

    @ColumnInfo(name = "dob")
    private String dob; // Stored as ISO date string (YYYY-MM-DD) or long timestamp



    @ColumnInfo(name = "guardian_id")
    private String guardian_id;

    @ColumnInfo(name = "photo")
    private String photo; // Stores file path or URI string to the saved image

    @ColumnInfo(name = "address_id")
    private String addressId;

    @ColumnInfo(name = "status")
    private int status; // e.g., 1 = Active, 0 = Inactive

    @ColumnInfo(name = "created_at")
    private long createdAt; // Unix timestamp (System.currentTimeMillis())

    @ColumnInfo(name = "updated_at")
    private long updatedAt;

    @ColumnInfo(name = "synced_at")
    private long syncedAt;

    @ColumnInfo(name = "deleted_at")
    private long deletedAt;

    // ==========================================
    // Constructor
    // ==========================================
    public StudentEntity() {
    }

    // ==========================================
    // Getters and Setters
    // ==========================================
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAdmissionNo() {
        return admissionNo;
    }

    public void setAdmissionNo(String admissionNo) {
        this.admissionNo = admissionNo;
    }

    public String getRollNumber() {
        return rollNumber;
    }

    public void setRollNumber(String rollNumber) {
        this.rollNumber = rollNumber;
    }

    public int getClassId() {
        return classId;
    }

    public void setClassId(int classId) {
        this.classId = classId;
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

    public String getDob() {
        return dob;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }



    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }


    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(long createdAt) {
        this.createdAt = createdAt;
    }

    public long getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(long updatedAt) {
        this.updatedAt = updatedAt;
    }

    public long getSyncedAt() {
        return syncedAt;
    }

    public void setSyncedAt(long syncedAt) {
        this.syncedAt = syncedAt;
    }

    public long getDeletedAt() {
        return deletedAt;
    }

    public void setDeletedAt(long deletedAt) {
        this.deletedAt = deletedAt;
    }


    public String getGuardian_id() {
        return guardian_id;
    }

    public void setGuardian_id(String guardian_id) {
        this.guardian_id = guardian_id;
    }

    public String getAddressId() {
        return addressId;
    }

    public void setAddressId(String addressId) {
        this.addressId = addressId;
    }
}
