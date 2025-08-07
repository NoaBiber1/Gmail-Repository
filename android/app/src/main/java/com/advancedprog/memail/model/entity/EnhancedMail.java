package com.advancedprog.memail.model.entity;

import androidx.room.Entity;

import java.io.Serializable;
import java.util.Date;

@Entity
public class EnhancedMail extends Mail implements Serializable {
    private String senderEmail;
    private String receiverEmail;
    private String senderName;
    private String receiverName;

    public EnhancedMail(String id, String sender, String receiver, String title, String content, Date time,
                        String folder, boolean isRead, boolean isFavorite, boolean isSpam,
                        String label, String draftId, String senderEmail, String receiverEmail,
                        String senderName, String receiverName) {
        super(id, sender, receiver, title, content, time, folder, isRead, isFavorite, isSpam,
                label, draftId);
        this.senderEmail = senderEmail;
        this.receiverEmail = receiverEmail;
        this.senderName = senderName;
        this.receiverName = receiverName;
    }

    public EnhancedMail(EnhancedMail mail) {
        super(mail);
        this.senderEmail = mail.getSenderEmail();
        this.receiverEmail = mail.getReceiverEmail();
        this.senderName = mail.getSenderName();
        this.receiverName = mail.getReceiverName();
    }

    public String getSenderEmail() {
        return senderEmail;
    }

    public void setSenderEmail(String senderEmail) {
        this.senderEmail = senderEmail;
    }

    public String getReceiverEmail() {
        return receiverEmail;
    }

    public void setReceiverEmail(String receiverEmail) {
        this.receiverEmail = receiverEmail;
    }

    public String getSenderName() {
        return senderName;
    }

    public void setSenderName(String senderName) {
        this.senderName = senderName;
    }

    public String getReceiverName() {
        return receiverName;
    }

    public void setReceiverName(String receiverName) {
        this.receiverName = receiverName;
    }
}
