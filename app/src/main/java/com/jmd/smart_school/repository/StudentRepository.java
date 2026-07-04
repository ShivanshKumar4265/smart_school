package com.jmd.smart_school.repository;

import android.content.Context;
import android.util.Log;

import androidx.lifecycle.MutableLiveData;

import com.jmd.smart_school.database.AppDatabase;
import com.jmd.smart_school.database.dao.StudentDao;
import com.jmd.smart_school.database.entity.StudentEntity;
import com.jmd.smart_school.services.AppExecutors;
import com.jmd.smart_school.utils.callbacks.InsertCallback;

import java.util.Calendar;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;


public class StudentRepository {
    private final StudentDao studentDao;


    public StudentRepository(Context context) {
        AppDatabase db = AppDatabase.getInstance(context);
        this.studentDao = db.studentDao();
    }


    public void insert(StudentEntity studentEntity, InsertCallback callback) {

        ExecutorService insertExecutor = AppExecutors.getInstance().databaseExecutor();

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
        insertExecutor.execute(runnable);
    }

}
