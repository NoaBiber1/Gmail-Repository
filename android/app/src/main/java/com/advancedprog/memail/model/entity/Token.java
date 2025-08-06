package com.advancedprog.memail.model.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

@Entity
public class Token implements Serializable {
    @PrimaryKey(autoGenerate = true)
    private int id;
    //"Bearer + actual bearer token (this is the server's token requests template)
    @SerializedName("token")
    private String accessToken;
    //token owner id
    private String ownerId;
    //each token in our program expires after 1 hour
    private long expiresAt;

    public Token() {}

    public Token(String accessToken, String ownerId, long expiresAt) {
        this.accessToken = accessToken;
        this.ownerId = ownerId;
        this.expiresAt = expiresAt;
    }

    //Copy constructor without expiration time
    public Token(Token t, long expiresAt) {
        this.id = t.id;
        this.accessToken = t.accessToken;
        this.ownerId = t.ownerId;
        this.expiresAt = expiresAt;
    }

    public int getId() {
        return id;
    }

    public String getAccessToken() {
        return accessToken;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public long getExpiresAt() {
        return expiresAt;
    }

    //determines if the token expired (1 hour has passed since its creation)
    public boolean isExpired() {
        return System.currentTimeMillis() >= expiresAt;
    }

    //used as the string we pass int the header for authentication
    public String authHeader() {
        return "Bearer " + accessToken;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public void setExpiresAt(long expiresAt) {
        this.expiresAt = expiresAt;
    }
    @Override
    public String toString() {
        return "Token{" +
                "id=" + id +
                ", accessToken='" + accessToken + '\'' +
                ", ownerId=" + ownerId +
                ", expiresAt=" + expiresAt +
                ", isExpired=" + isExpired() +
                '}';
    }

}
