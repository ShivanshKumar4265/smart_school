package com.jmd.smart_school.view_model;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.jmd.smart_school.database.entity.StudentEntity;
import com.jmd.smart_school.pojo.GuardianPojo;
import com.jmd.smart_school.pojo.StudentPojo;
import com.jmd.smart_school.repository.StudentRepository;

public class StudentViewModel extends AndroidViewModel {

    private StudentRepository studentRepository;

    private final MutableLiveData<String> validationError = new MutableLiveData<>();

    public StudentViewModel(@NonNull Application application) {
        super(application);
        studentRepository = new StudentRepository(application);
    }

    public void insert(StudentEntity studentEntity) {
        studentRepository.insert(studentEntity);
    }

    public MutableLiveData<Long> getInsertStudentResult() {

        return studentRepository.getInsertStudentResult();

    }

    public LiveData<String> getValidationError() {
        return validationError;
    }

    public void insertStudent(StudentPojo studentPojo, GuardianPojo guardianPojo) {

        if (studentPojo.getFullName().trim().isEmpty()) {

            validationError.setValue("Student name is required");
            return;

        }

        if (studentPojo.getPhoneNumber().trim().isEmpty()) {

            validationError.setValue("Student phone number is required");
            return;

        }

        if (studentPojo.getAadharNumber().trim().isEmpty()) {

            validationError.setValue("Aadhar number is required");
            return;

        }

        if (studentPojo.getClas().trim().isEmpty()) {

            validationError.setValue("Class is required");
            return;

        }

        if (studentPojo.getAddress().trim().isEmpty()) {

            validationError.setValue("Address is required");
            return;

        }

        if (guardianPojo.getName().trim().isEmpty()) {

            validationError.setValue("Guardian name is required");
            return;

        }

        if (guardianPojo.getMobileNumber().trim().isEmpty()) {

            validationError.setValue("Guardian mobile number is required");
            return;

        }

        if (guardianPojo.getGuardianAddress().trim().isEmpty()) {

            validationError.setValue("Guardian address is required");
            return;

        }

        // Business validation passed

        StudentEntity student = new StudentEntity();

        // map pojo -> entity

//        studentRepository.insert(student);
    }


}
