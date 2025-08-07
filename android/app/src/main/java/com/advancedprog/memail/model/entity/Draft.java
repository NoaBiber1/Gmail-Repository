package com.advancedprog.memail.model.entity;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity
public class Draft {
    @PrimaryKey
    @NonNull
    private final String id;
    private String title;
    private String content;
    private String receiver;
    private final String sender;
    private long time;

    public Draft(@NonNull String id, String title, String content, String receiver, String sender, long time) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.receiver = receiver;
        this.sender = sender;
        this.time = time;
    }

    @NonNull
    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }

    public String getReceiver() {
        return receiver;
    }

    public String getSender() {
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

    public void setReceiver(String receiver) {
        this.receiver = receiver;
    }

    public void setTime(long time) {
        this.time = time;
    }
}


