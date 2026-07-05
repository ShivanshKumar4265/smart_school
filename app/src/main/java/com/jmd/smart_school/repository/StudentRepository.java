package com.jmd.smart_school.repository;

import android.content.Context;
import android.util.Log;

import androidx.lifecycle.MutableLiveData;

import com.jmd.smart_school.database.AppDatabase;
import com.jmd.smart_school.database.dao.StudentDao;
import com.jmd.smart_school.database.entity.StudentEntity;
import com.jmd.smart_school.services.AppExecutors;
import com.jmd.smart_school.utils.callbacks.FoundCallback;
import com.jmd.smart_school.utils.callbacks.InsertCallback;

import java.util.Calendar;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;


public class StudentRepository {
    private final StudentDao studentDao;
    private final ExecutorService databaseExecutor;

    public StudentRepository(Context context) {
        AppDatabase db = AppDatabase.getInstance(context);
        this.databaseExecutor = AppExecutors.getInstance().databaseExecutor();
        this.studentDao = db.studentDao();
    }


    public void insert(StudentEntity studentEntity, InsertCallback<Long> callback) {

        Runnable runnable = new Runnable() {
            @Override
            public void run() {
                try {

                    long result = studentDao.insert(studentEntity);
                    callback.onSuccess(result);

                } catch (Exception e) {
                    Log.d("[Stalker] insert Student Exception", e.getMessage());
                    callback.onError(e);

                }

            }
        };
        databaseExecutor.execute(runnable);
    }

    public void findByPhoneNumber(String phoneNumber, FoundCallback<StudentEntity> foundCallback) {
        Runnable runnable = new Runnable() {
            @Override
            public void run() {
                try {
                    StudentEntity studentEntity = studentDao.findByPhone(phoneNumber);
                    foundCallback.onFound(studentEntity);
                } catch (Exception e) {
                    Log.d("[Stalker] findByPhoneNumber Exception", e.getMessage());
                    foundCallback.onError(e);
                }
            }
        };
        databaseExecutor.execute(runnable
        );
    }


    public StudentEntity findByPhoneNumberAsync(String phoneNumber) {
        StudentEntity studentEntity = studentDao.findByPhone(phoneNumber);
        return studentEntity;
    }

    public StudentEntity findByAadharAsync(String aadharNumber) {
        StudentEntity studentEntity = studentDao.findByAadhar(aadharNumber);
        return studentEntity;
    }

    public void findByAadhar(String aadharNumber, FoundCallback<StudentEntity> foundCallback) {
        Runnable runnable = new Runnable() {
            @Override
            public void run() {
                try {
                    StudentEntity studentEntity = studentDao.findByAadhar(aadharNumber);
                    foundCallback.onFound(studentEntity);
                } catch (Exception e) {
                    Log.d("[Stalker] findByPhoneNumber Exception", e.getMessage());
                    foundCallback.onError(e);
                }
            }
        };
        databaseExecutor.execute(runnable
        );
    }

}
