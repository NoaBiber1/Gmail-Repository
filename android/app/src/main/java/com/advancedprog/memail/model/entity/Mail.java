package com.advancedprog.memail.model.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import java.util.Date;


@Entity
public class Mail {
    @PrimaryKey
    private final int id;

    private final int sender;

    private final int receiver;

    private String title;

    private String content;

    private final Date time;

    private String folder;

    private boolean isRead;

    private boolean isFavorite;

    private boolean isSpam;

    private String labels;  //labels separated by ',' like: "1, 2, 3"

    public Mail(int id, int sender, int receiver, String title, String content, Date time,
                String folder, boolean isRead, boolean isFavorite, boolean isSpam, String labels){
        this.id = id;
        this.sender = sender;
        this.receiver = receiver;
        this.title = title;
        this.content = content;
        this.time = time;
        this.folder = folder;
        this.isRead = isRead;
        this.isFavorite = isFavorite;
        this.isSpam = isSpam;
        this.labels = labels;
    }

    public int getId() {
        return id;
    }

    public int getSender() {
        return sender;
    }

    public int getReceiver() {
        return receiver;
    }

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }

    public Date getTime() {
        return time;
    }

    public String getFolder() {
        return folder;
    }

    public boolean getIsRead() {
        return isRead;
    }

    public boolean getIsFavorite() {
        return isFavorite;
    }

    public boolean getIsSpam() {
        return isSpam;
    }

    public String getLabels() {
        return labels;
    }
}