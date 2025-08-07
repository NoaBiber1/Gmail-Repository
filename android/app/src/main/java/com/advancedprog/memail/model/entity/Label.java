package com.advancedprog.memail.model.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity
public class Label {
    @PrimaryKey
    private final int id;

    private String name;

    private final int userId;

    public Label(int id, String name, int userId){
        this.id = id;
        this.name = name;
        this.userId = userId;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getUserId() {
        return userId;
    }

}