package com.advancedprog.memail.model.helpers;
import androidx.room.TypeConverter;
import java.util.Date;

public class Converters {

    //Time converters

    @TypeConverter
    public static Date fromTimestamp(Long value) {
        return value == null ? null : new Date(value);
    }

    @TypeConverter
    public static Long dateToTimestamp(Date date) {
        return date == null ? null : date.getTime();
    }
}