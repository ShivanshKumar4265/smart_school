package com.jmd.smart_school.database.entity;

import androidx.room.Entity;
import androidx.room.ColumnInfo;
import androidx.room.Index;
import androidx.room.PrimaryKey;

@Entity(
        tableName = "students",
        indices = {
                @Index(value = {"aadhar_number"}, unique = true),
                @Index(value = {"roll_number"}, unique = true)
        }
)
public class StudentEntity {

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    private Long id;

    @ColumnInfo(name = "roll_number")
    private String rollNumber;

    @ColumnInfo(name = "name")
    private String name;

    @ColumnInfo(name = "phone_number")
    private String phoneNumber;

    @ColumnInfo(name = "aadhar_number")
    private String aadharNumber;

    @ColumnInfo(name = "class")
    private String classes;

    @ColumnInfo(name = "address")
    private String address;

    @ColumnInfo(name = "status")
    private String status;
    @ColumnInfo(name = "guardian_id")
    private String guardian_id;

    @ColumnInfo(name = "photo")
    private String photo;

    @ColumnInfo(name = "created_at")
    private long createdAt;
    @ColumnInfo(name = "updated_at")
    private long updatedAt;

    @ColumnInfo(name = "synced_at")
    private long syncedAt;

    @ColumnInfo(name = "deleted_at")
    private long deletedAt;

    public StudentEntity() {
    }

    public StudentEntity( String rollNumber, String name, String phoneNumber, String aadharNumber, String classes, String address, String status, String guardian_id, String photo, long createdAt, long updatedAt, long syncedAt, long deletedAt) {
        this.rollNumber = rollNumber;
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.aadharNumber = aadharNumber;
        this.classes = classes;
        this.address = address;
        this.status = status;
        this.guardian_id = guardian_id;
        this.photo = photo;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.syncedAt = syncedAt;
        this.deletedAt = deletedAt;
    }

    public StudentEntity(String rollNumber, String name, String phoneNumber, String aadharNumber, String classes, String address, String status, String photo, long createdAt, long updatedAt, long syncedAt, long deletedAt) {
        
        this.rollNumber = rollNumber;
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.aadharNumber = aadharNumber;
        this.classes = classes;
        this.address = address;
        this.status = status;
        this.photo = photo;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.syncedAt = syncedAt;
        this.deletedAt = deletedAt;
    }

    public String getClasses() {
        return classes;
    }

    public void setClasses(String classes) {
        this.classes = classes;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }  //2026-SHI-2AD0

    public String getRollNumber() {
        return rollNumber;
    }

    public void setRollNumber(String rollNumber) {
        this.rollNumber = rollNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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

    public String getclasses() {
        return classes;
    }

    public void setclasses(String classes) {
        this.classes = classes;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getGuardian_id() {
        return guardian_id;
    }

    public void setGuardian_id(String guardian_id) {
        this.guardian_id = guardian_id;
    }

    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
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
}
