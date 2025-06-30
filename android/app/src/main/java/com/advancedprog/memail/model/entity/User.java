package com.advancedprog.memail.model.entity;

import android.media.Image;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

import com.advancedprog.memail.model.helpers.Date;

@Entity
public class User {
    @PrimaryKey
    private final int id;
    private final String name;
    private final String gender;
    private final int birthDay;
    private final int birthMonth;
    private final int birthYear;
    private final String username;
    private final String password;
    //file's path
    private final String avatar;

    public User(
            int id,
            String name,
            String gender,
            Date birthday,
            String username,
            String password,
            String avatar
    ) {
        this.id = id;
        this.name = name;
        this.gender = gender;
        this.birthDay = birthday.getDay();
        this.birthMonth = birthday.getMonth();
        this.birthYear = birthday.getYear();
        this.username = username;
        this.password = password;
        this.avatar = avatar;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getGender() {
        return gender;
    }

    public int getBirthDay() {
        return birthDay;
    }

    public int getBirthMonth() {
        return birthMonth;
    }

    public int getBirthYear() {
        return birthYear;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getAvatar() {
        return avatar;
    }
}

