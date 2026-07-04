package com.jmd.smart_school.repository;

import android.content.Context;

import androidx.lifecycle.MutableLiveData;

import com.jmd.smart_school.database.AppDatabase;
import com.jmd.smart_school.database.dao.StudentDao;
import com.jmd.smart_school.database.entity.StudentEntity;
import com.jmd.smart_school.services.AppExecutors;

import java.util.Calendar;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;


public class StudentRepository {
    private final StudentDao studentDao;

    public final MutableLiveData<Long> insertStudentResult = new MutableLiveData<>();

    public StudentRepository(Context context) {
        AppDatabase db = AppDatabase.getInstance(context);
        this.studentDao = db.studentDao();
    }


    public void insert(StudentEntity studentEntity) {

        ExecutorService insertExecutor = AppExecutors.getInstance().databaseExecutor();

        Runnable runnable = new Runnable() {
            @Override
            public void run() {
                try {

                    long result = studentDao.insert(studentEntity);
                    insertStudentResult.postValue(result);

                } catch (Exception e) {

                    insertStudentResult.postValue(-1L);

                }

            }
        };

        insertExecutor.execute(runnable);

    }

    public MutableLiveData<Long> getInsertStudentResult() {

        return insertStudentResult;

    }


}
