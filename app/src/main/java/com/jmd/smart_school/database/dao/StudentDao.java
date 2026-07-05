package com.jmd.smart_school.database.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Transaction;

import com.jmd.smart_school.database.entity.StudentEntity;

@Dao
public interface StudentDao {
    @Insert(onConflict = OnConflictStrategy.ABORT)
    @Transaction
    long insert(StudentEntity studentEntity);

    @Query("SELECT * FROM students WHERE phone_number = :phone LIMIT 1")
    StudentEntity findByPhone(String phone);

    @Query("SELECT * FROM students WHERE aadhar_number = :aadharNo LIMIT 1")
    StudentEntity findByAadhar(String aadharNo);
}
