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
    private final Date birthday;
    private final String username;
    private final String password;
    private final Image avatar;

    public User(
            int id,
            String name,
            String gender,
            Date birthday,
            String username,
            String password,
            Image avatar
    ) {
        this.id = id;
        this.name = name;
        this.gender = gender;
        this.birthday = new Date(birthday);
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

    public Date getBirthday() {
        return birthday;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public Image getAvatar() {
        return avatar;
    }
}

