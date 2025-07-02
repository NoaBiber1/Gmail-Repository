package com.advancedprog.memail.model.entity;

import androidx.room.Entity;

import java.util.Date;


@Entity(primaryKeys = {"id", "label"})
public class Mail {
    private final Integer id;

    private final Integer sender;

    private final Integer receiver;

    private String title;

    private String content;

    private final Date time;

    private String folder;

    private Boolean isRead;

    private Boolean isFavorite;

    private Boolean isSpam;

    private final Integer label;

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

    public Integer getId() {
        return id;
    }

    public Integer getSender() {
        return sender;
    }

    public Integer getReceiver() {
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

    public Boolean getIsRead() {
        return isRead;
    }

    public void setIsRead(boolean isRead) {
        this.isRead = isRead;
    }

    public Boolean getIsFavorite() {
        return isFavorite;
    }

    public void setIsFavorite(boolean isFavorite) {
        this.isFavorite = isFavorite;
    }

    public Boolean getIsSpam() {
        return isSpam;
    }

    public void setIsSpam(boolean isSpam) {
        this.isSpam = isSpam;
    }

    public Integer getLabel() {
        return label;
    }

    public Integer getDraftId() {
        return draftId;
    }
}