package com.advancedprog.memail.model.helpers;

import java.util.ArrayList;
import java.util.Arrays;

public class Date {
    private final int day;
    private final int month;
    private final int year;

    public Date(int day, int month, int year) {
        this.day = day;
        this.month = month;
        this.year = year;
    }

    public Date(Date date) {
        this.day = date.getDay();
        this.month = date.getMonth();
        this.year = date.getYear();
    }

    public int getDay() {
        return day;
    }

    public int getMonth() {
        return month;
    }

    public int getYear() {
        return year;
    }

    public static boolean isNumInRange(int num, int min, int max) {
        return (num <= max) && (num >= min);
    }

    //validates the combination of a day and a month
    public static boolean validateDayAndMonth(int day, int month) {
    int minDay = 1, febMaxDays = 29;
    ArrayList<Integer> monthsWith30D = new ArrayList<>(Arrays.asList(4, 6, 9, 11));
    ArrayList<Integer> monthsWith31D = new ArrayList<>(Arrays.asList(1, 3, 5, 7, 10, 12));
    int maxDay;

    if (monthsWith31D.contains(month)) maxDay = 31;
    else if (monthsWith30D.contains(month)) maxDay = 30;
    else maxDay = febMaxDays;

    return isNumInRange(day, minDay, maxDay);
    }

    public static boolean validateDate(int day, int month, int year) {
    int minMonth = 1, maxMonth = 12;
    int maxYear = java.util.Calendar.getInstance().get(java.util.Calendar.YEAR);
    //google's max age allowed
    int maxAge = 130;
    int minYear = maxYear - maxAge;

    return isNumInRange(year, minYear, maxYear) && isNumInRange(month, minMonth, maxMonth) &&
            validateDayAndMonth(day, month);
    }

    public static int monthToNum(String month) {
        int error = -1;

        switch (month) {
            case "January":
                return 1;

            case "February":
                return 2;

            case "March":
                return 3;

            case "April":
                return 4;

            case "May":
                return 5;

            case "June":
                return 6;

            case "July":
                return 7;

            case "August":
                return 8;

            case "September":
                return 9;

            case "October":
                return 10;

            case "November":
                return 11;

            case "December":
                return 12;

            default:
                return error;
        }
    }
}
