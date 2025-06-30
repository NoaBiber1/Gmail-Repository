package com.advancedprog.memail.model.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity
public class Draft {
    @PrimaryKey
    private final int id;
    private String title;
    private String content;
    private int receiver;
    private final int sender;
    private long time;

    public Draft(int id, String title, String content, int receiver, int sender, long time) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.receiver = receiver;
        this.sender = sender;
        this.time = time;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }

    public int getReceiver() {
        return receiver;
    }

    public int getSender() {
        return sender;
    }

    public long getTime() {
        return time;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setReceiver(int receiver) {
        this.receiver = receiver;
    }

    public void setTime(long time) {
        this.time = time;
    }
}


