package com.jmd.smart_school.services;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class AppExecutors {

    private static volatile AppExecutors INSTANCE;

    // 1. Single thread for sequential database operations (Inserts, Updates, Deletes)
    private final ExecutorService databaseExecutor;

    // 2. A pool of threads for heavy tasks (Network calls, PDF generation, Image processing)
    private final ExecutorService heavyWorkExecutor;

    private AppExecutors() {
        databaseExecutor = Executors.newSingleThreadExecutor();
        // Creates a pool of 3 threads that can run tasks at the exact same time
        heavyWorkExecutor = Executors.newFixedThreadPool(3);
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

    public ExecutorService heavyWorkExecutor() {
        return heavyWorkExecutor;
    }
}