package com.jmd.smart_school.services;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class AppExecutors {

    // this is singleton pattern
    private static volatile AppExecutors INSTANCE;

    private final ExecutorService databaseExecutor;

    private AppExecutors() {
        databaseExecutor = Executors.newSingleThreadExecutor();
    }

    public static AppExecutors getInstance() {

        if (INSTANCE == null) {

            synchronized(AppExecutors.class) {

                if (INSTANCE == null) {

                    INSTANCE = new AppExecutors();

                }

            }

        }
        return INSTANCE;

    }

    public ExecutorService databaseExecutor() {

        return databaseExecutor;

    }

}
