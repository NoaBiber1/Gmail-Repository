package com.advancedprog.memail.model.entity;

import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

import java.util.Date;


@Entity
public class Mail {
    @PrimaryKey(autoGenerate = true)
    private Integer id;

    private Integer sender;

    private Integer receiver;

    private String title;

    private String content;

    private Date time;

    private String folder;

    private Boolean isRead;

    private Boolean isFavorite;

    private Boolean isSpam;

    private Integer label;

    private Integer draftId;

    public Mail(int sender, int receiver, String title, String content, Date time,
                String folder, boolean isRead, boolean isFavorite, boolean isSpam, int label,
                Integer draftId) {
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
    @Ignore
    public Mail() {
        this.sender = 0;
        this.receiver = 0;
        this.title = "";
        this.content = "";
        this.time = new Date();
        this.folder = "";
        this.isRead = false;
        this.isFavorite = false;
        this.isSpam = false;
        this.label = 0;
        this.draftId = null;
    }

    //folder query
    @Ignore
    public Mail(int receiver, String folder) {
        this.sender = 0;
        this.receiver = receiver;
        this.title = "";
        this.content = "";
        this.time = new Date();
        this.folder = folder;
        this.isRead = false;
        this.isFavorite = false;
        this.isSpam = false;
        this.label = 0;
        this.draftId = null;
    }

    //label query
    @Ignore
    public Mail(int receiver, Integer label) {
        this.sender = 0;
        this.receiver = receiver;
        this.title = "";
        this.content = "";
        this.time = new Date();
        this.folder = "";
        this.isRead = false;
        this.isFavorite = false;
        this.isSpam = false;
        this.label = label;
        this.draftId = null;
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
public void setSender(Integer sender) {
    this.sender = sender;
}

public void setReceiver(Integer receiver) {
    this.receiver = receiver;
}

public void setTitle(String title) {
    this.title = title;
}

public void setContent(String content) {
    this.content = content;
}

public void setTime(Date time) {
    this.time = time;
}

public void setFolder(String folder) {
    this.folder = folder;
}

public void setLabel(Integer label) {
    this.label = label;
}
    public void setId(Integer id) {
        this.id = id;
    }

    public void setDraftId(Integer draftId) {
        this.draftId = draftId;
    }

}

