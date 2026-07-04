package com.jmd.smart_school.database;

import android.content.Context;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;

import com.jmd.smart_school.database.dao.StudentDao;
import com.jmd.smart_school.database.entity.StudentEntity;

@Database(
        entities = {StudentEntity.class},
        version = 1,
        exportSchema = true  // export JSON schema for migration testing
)
@TypeConverters(AppTypeConverters.class)
public abstract class AppDatabase extends RoomDatabase {
    private static volatile AppDatabase INSTANCE;

    /**
     * Code Generation: When you build your app,
     * the Room Annotation Processor sees these abstract methods.
     * It then automatically writes the implementation code for you in a
     * generated file (usually named AppDatabase_Impl).
     *
     */
    public abstract StudentDao studentDao();

    public static AppDatabase getInstance(Context context) {
        /**
         * Why two null checks?
         * Because another thread may have already initialized the singleton while
         * this thread was waiting for the synchronized block.
         *
         * Room.inMemoryDatabaseBuilder(...) Creates temporary database.
         * /data/data/com.jmd.smart_school/databases/smart_school.db
         */
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(
                                    context.getApplicationContext(),
                                    AppDatabase.class,
                                    "smart_school.db"
                            )
//                            .addMigrations(MIGRATION_1_2)
                            .addCallback(new Callback() {
                                @Override
                                public void onCreate(@NonNull SupportSQLiteDatabase db) {
                                    // Prepopulate database
                                    Log.d(getClass().toString(), db.getPath() +" created ");
                                }

                                //wheever app opens, or whever only the first time we acall the getInstance
                                @Override
                                public void onOpen(@NonNull SupportSQLiteDatabase db) {
                                    super.onOpen(db);
                                    Log.d(getClass().toString(), db.getPath() +" opened connection ");
                                }

                                @Override
                                public void onDestructiveMigration(@NonNull SupportSQLiteDatabase db) {
                                    super.onDestructiveMigration(db);
                                    Log.d(getClass().toString(), db.getPath() +" db onDestructiveMigration ");
                                }
                            })
                            .build();
                }
            }
        }
        return INSTANCE;
    }

}