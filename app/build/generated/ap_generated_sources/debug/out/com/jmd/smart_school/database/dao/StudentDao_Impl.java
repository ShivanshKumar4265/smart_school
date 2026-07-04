package com.jmd.smart_school.database.dao;

import androidx.annotation.NonNull;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.jmd.smart_school.database.entity.StudentEntity;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Collections;
import java.util.List;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class StudentDao_Impl implements StudentDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<StudentEntity> __insertionAdapterOfStudentEntity;

  public StudentDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfStudentEntity = new EntityInsertionAdapter<StudentEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `students` (`id`,`admission_no`,`roll_number`,`class_id`,`name`,`gender`,`dob`,`guardian_id`,`photo`,`address_id`,`status`,`created_at`,`updated_at`,`synced_at`,`deleted_at`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final StudentEntity entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindLong(1, entity.getId());
        }
        if (entity.getAdmissionNo() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getAdmissionNo());
        }
        if (entity.getRollNumber() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getRollNumber());
        }
        statement.bindLong(4, entity.getClassId());
        if (entity.getName() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getName());
        }
        if (entity.getGender() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getGender());
        }
        if (entity.getDob() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getDob());
        }
        if (entity.getGuardian_id() == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.getGuardian_id());
        }
        if (entity.getPhoto() == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.getPhoto());
        }
        if (entity.getAddressId() == null) {
          statement.bindNull(10);
        } else {
          statement.bindString(10, entity.getAddressId());
        }
        statement.bindLong(11, entity.getStatus());
        statement.bindLong(12, entity.getCreatedAt());
        statement.bindLong(13, entity.getUpdatedAt());
        statement.bindLong(14, entity.getSyncedAt());
        statement.bindLong(15, entity.getDeletedAt());
      }
    };
  }

  @Override
  public long insert(final StudentEntity studentEntity) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      final long _result = __insertionAdapterOfStudentEntity.insertAndReturnId(studentEntity);
      __db.setTransactionSuccessful();
      return _result;
    } finally {
      __db.endTransaction();
    }
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
