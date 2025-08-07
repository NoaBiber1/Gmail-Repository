package com.advancedprog.memail.model.entity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

import java.util.Objects;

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

    public User() {
    }

    @Ignore
    public User(Intent intent) {
        Bundle extras = intent.getExtras();
        if (extras == null) {
            return;
        }
        this.id = Objects.requireNonNull(extras.getString("id"));
        this.name = extras.getString("name");
        if (extras.getString("surname") != null) {
            this.surname = extras.getString("surname");
        }
        this.gender = extras.getString("gender");
        this.day = extras.getInt("day");
        this.month = extras.getInt("month");
        this.year = extras.getInt("year");
        this.username = extras.getString("username");
        this.password = extras.getString("password");
        this.confirmPassword = extras.getString("password");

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

    @Ignore
    public User(
            @NonNull String id,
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
        this.id = id;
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
        this.id = "";
        this.username = username;
        this.password = password;
    }

    @NonNull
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

    public String getAvatar() {
        return avatar;
    }

    public void setId(@NonNull String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setDay(int day) {
        this.day = day;
    }

    public void setMonth(int month) {
        this.month = month;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setConfirmPassword(String confirmPassword) {
        this.confirmPassword = confirmPassword;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }
}