package com.advancedprog.memail.model.entity;

import androidx.room.Entity;

import java.util.Date;


@Entity(primaryKeys = {"id", "label"})
public class Mail {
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

    private final int label;

    private Integer draftId;

    public Mail(int id, int sender, int receiver, String title, String content, Date time,
                String folder, boolean isRead, boolean isFavorite, boolean isSpam, int label,
                Integer draftId) {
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
        this.label = label;
        this.draftId = draftId;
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

    public int getLabel() {
        return label;
    }

    public Integer getDraftId() {
        return draftId;
    }
}