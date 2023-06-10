package com.example.d308.util;

import androidx.room.TypeConverter;

import java.time.LocalTime;
import java.util.Date;

public class Converters {
    @TypeConverter
    public static Date fromTimestamp(Long value) {
        return value == null ? null : new Date(value);
    }

    @TypeConverter
    public static Long dateToTimestamp(Date date) {
        return date == null ? null : date.getTime();
    }

    @TypeConverter
    public static LocalTime toTime(String time) {
        return time == null ? null : LocalTime.parse(time);
    }

    @TypeConverter
    public static String fromTime(LocalTime time) {
        return time == null ? null : time.toString();
    }
}