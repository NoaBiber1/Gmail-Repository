package com.advancedprog.memail.model.entity;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

import java.io.Serializable;
import java.util.Date;


@Entity
public class Mail implements Serializable {
    @PrimaryKey
    @NonNull
    private final String id;

    private String sender;

    private String receiver;

    private String title;

    private String content;

    private Date time;

    private String folder;

    private Boolean isRead;

    private Boolean isFavorite;

    private Boolean isSpam;

    private String label;

    private String draftId;
    public Mail(@NonNull String id, String sender, String receiver, String title, String content, Date time,
                String folder, boolean isRead, boolean isFavorite, boolean isSpam, String label,
                String draftId) {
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
    @Ignore
    public Mail() {
        this.id = "";
        this.sender = "";
        this.receiver = "";
        this.title = "";
        this.content = "";
        this.time = new Date();
        this.folder = "";
        this.isRead = false;
        this.isFavorite = false;
        this.isSpam = false;
        this.label = "";
        this.draftId = "";
    }

    //folder query
    @Ignore
    public Mail(String receiver, String folder) {
        this.id = "";
        this.sender = "";
        this.receiver = receiver;
        this.title = "";
        this.content = "";
        this.time = new Date();
        this.folder = folder;
        this.isRead = false;
        this.isFavorite = false;
        this.isSpam = false;
        this.label = "";
        this.draftId = "";
    }

    //label query
    @Ignore
    public Mail(String receiver, String label, int num) {
        this.id = "";
        this.sender = "";
        this.receiver = receiver;
        this.title = "";
        this.content = "";
        this.time = new Date();
        this.folder = "";
        this.isRead = false;
        this.isFavorite = false;
        this.isSpam = false;
        this.label = label;
        this.draftId = "";
    }
    @Ignore
    public Mail(String receiver, String title, String content){
        this.id = "";
        this.sender = "";
        this.receiver = receiver;
        this.title = title;
        this.content = content;
        this.time = new Date();
        this.folder = "sent";
        this.isRead = false;
        this.isFavorite = false;
        this.isSpam = false;
        this.label = "";
        this.draftId = "";
    }

    public Mail(Mail mail) {
        this.id = mail.getId();
        this.sender = mail.getSender();
        this.receiver = mail.getReceiver();
        this.title = mail.getTitle();
        this.content = mail.getContent();
        this.time = mail.getTime();
        this.folder = mail.getFolder();
        this.isRead = mail.getIsRead();
        this.isFavorite = mail.getIsFavorite();
        this.isSpam = mail.getIsSpam();
        this.label = mail.getLabel();
        this.draftId = mail.getDraftId();
    }

    @NonNull
    public String getId() {
        return id;
    }

    public String getSender() {
        return sender;
    }

    public String getReceiver() {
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

    public String getLabel() {
        return label;
    }

    public String getDraftId() {
        return draftId;
    }

    public void setSender(String sender) {
        this.sender = sender;
    }

    public void setReceiver(String receiver) {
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

    public void setLabel(String label) {
        this.label = label;
    }

    public void setDraftId(String draftId) {
        this.draftId = draftId;
    }

}
