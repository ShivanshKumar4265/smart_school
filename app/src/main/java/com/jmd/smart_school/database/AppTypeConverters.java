package com.jmd.smart_school.database;

import androidx.room.TypeConverter;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.util.Date;
import java.util.List;

public class AppTypeConverters {
    @TypeConverter
    public static Date fromTimestamp(Long value) {
        return value == null ? null : new Date(value);
    }

    @TypeConverter
    public static Long toTimestamp(Date date) {
        return date == null ? null : date.getTime();
    }

    @TypeConverter
    public static List<String> fromJson(String json) {
        return new Gson().fromJson(json, new TypeToken<List<String>>(){}.getType());
    }

    @TypeConverter
    public static String toJson(List<String> list) {
        return new Gson().toJson(list);
    }
}