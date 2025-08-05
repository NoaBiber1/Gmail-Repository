package com.advancedprog.memail.model.entity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

@Entity
public class User {
    @PrimaryKey
    @NonNull
    private String id;
    private String name;
    private String surname = "";
    private String gender;
    private int day;
    private int month;
    private int year;
    private String username;
    private String password;
    private String confirmPassword;
    private String avatar = "temp";

    public User(Intent intent) {
        Bundle extras = intent.getExtras();
        if(extras == null) {
            return;
        }
        this.name = extras.getString("name");
        if(extras.getString("surname") != null) {
            this.surname = extras.getString("surname");
        }
        this.gender = extras.getString("gender");
        this.day = extras.getInt("day");
        this.month = extras.getInt("month");
        this.year = extras.getInt("year");
        this.username = extras.getString("username");
        this.password = extras.getString("password");
        this.confirmPassword = extras.getString("password");
        // 1-liner you can paste right after you fill the fields
        Log.d("RegisterDebug",
                "name=" + name +
                        ", surname=" + surname +
                        ", gender=" + gender +
                        ", day=" + day +
                        ", month=" + month +
                        ", year=" + year +
                        ", username=" + username +
                        ", password=" + password +
                        ", confirmPassword=" + confirmPassword +
                        ", avatar =" + avatar);

    }

    public User(
            String name,
            String surname,
            String gender,
            int day,
            int month,
            int year,
            String username,
            String password,
            String confirmPassword,
            String avatar
    ) {
        this.name = name;
        this.surname = surname;
        this.gender = gender;
        this.day = day;
        this.month = month;
        this.year = year;
        this.username = username;
        this.password = password;
        this.confirmPassword = confirmPassword;
        this.avatar = avatar;
    }

    //Login constructor
    @Ignore
    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public String getGender() {
        return gender;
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

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getConfirmPassword() {
        return confirmPassword;
    }

    public  String getAvatar() {
        return avatar;
    }

    public void setId(String id) {
        this.id = id;
    }
}

