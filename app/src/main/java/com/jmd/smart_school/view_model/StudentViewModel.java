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
import com.jmd.smart_school.utils.Validator;
import com.jmd.smart_school.utils.callbacks.InsertCallback;

public class StudentViewModel extends AndroidViewModel {

    private final MutableLiveData<String> validationError =
            new MutableLiveData<>();
    private final MutableLiveData<Boolean> isLoading =
            new MutableLiveData<>();

    private final MutableLiveData<String> errorMessage =
            new MutableLiveData<>();

    private final MutableLiveData<String> successMessage =
            new MutableLiveData<>();
    private final StudentRepository studentRepository;

    public StudentViewModel(@NonNull Application application) {
        super(application);
        studentRepository = new StudentRepository(application);

    }

    public LiveData<Boolean> getIsLoading() {
        return isLoading;
    }

    public LiveData<String> getErrorMessage() {
        return errorMessage;
    }

    public LiveData<String> getSuccessMessage() {
        return successMessage;
    }

    public void insertStudent(StudentEntity studentEntity) {
        studentRepository.insert(studentEntity, new InsertCallback() {
            @Override
            public void onSuccess(long rowId) {
                isLoading.postValue(false);
                if (rowId > 0) {
                    successMessage.postValue("Student Added Successfully");
                } else {
                    errorMessage.postValue("Failed to add student");
                }
            }

            @Override
            public void onError(Exception e) {
                isLoading.postValue(false);

                errorMessage.postValue(e.getMessage());
            }
        });
    }


    public LiveData<String> getValidationError() {
        return validationError;
    }

    public void insertStudentAndGuardian(StudentPojo studentPojo, GuardianPojo guardianPojo) {

        isLoading.setValue(true);

        // Validate Student Fields
        if (studentPojo.getFullName().trim().isEmpty()) {
            validationError.setValue("Student name is required");
            isLoading.setValue(false);
            return;
        }

        if (!Validator.isValidPhone(studentPojo.getPhoneNumber().trim())) {
            validationError.setValue("Invalid phone number. Must be 10 digits.");
            isLoading.setValue(false);

            return;
        }

        if (!Validator.isValidAadhaar(studentPojo.getAadharNumber().trim().replace(" ", ""))) {
            validationError.setValue("Invalid Aadhaar number. Must be 12 digits.");
            isLoading.setValue(false);

            return;
        }

        if (studentPojo.getClas().trim().isEmpty()) {
            validationError.setValue("Class is required");
            isLoading.setValue(false);

            return;
        }

        // Validate Guardian Fields
        if (guardianPojo.getName().trim().isEmpty()) {
            validationError.setValue("Guardian name is required");
            isLoading.setValue(false);

            return;
        }

        if (!Validator.isValidPhone(guardianPojo.getMobileNumber().trim())) {
            validationError.setValue("Invalid guardian mobile number.");
            isLoading.setValue(false);

            return;
        }

        long currentTime;
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
            // For modern devices, use LocalDate
            currentTime = java.time.LocalDate.now().toEpochDay();
        } else {
            // For older devices, convert current time to days
            currentTime = System.currentTimeMillis() / (24 * 60 * 60 * 1000);
        }


        insertStudent(
                new StudentEntity(
                        Validator.generateRollNumber(studentPojo.getFullName()),
                        studentPojo.getFullName(),
                        studentPojo.getPhoneNumber(),
                        studentPojo.getAadharNumber().replace(" ", ""),
                        studentPojo.getClas(),
                        studentPojo.getAddress(),
                        studentPojo.getStatus(),
                        null,
                        studentPojo.getImageUri(),
                        currentTime,
                        currentTime,
                        0,
                        0
                )
        );

    }
}
