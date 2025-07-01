package com.advancedprog.memail.model.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity
public class Token {
    @PrimaryKey(autoGenerate = true)
    private final int id;
    //actual bearer token
    private final String accessToken;
    //token owner id
    private final int ownerId;
    //each token in our program expires after 1 hour
    private final long expiresAt;

    public Token(int id, String accessToken, int ownerId, long expiresAt) {
        this.id = id;
        this.accessToken = accessToken;
        this.ownerId = ownerId;
        this.expiresAt = expiresAt;
    }

    public int getId() {
        return id;
    }

    public String getAccessToken() {
        return accessToken;
    }

    public int getOwnerId() {
        return ownerId;
    }

    public long getExpiresAt() {
        return expiresAt;
    }

    //determines if the token expired (1 hour has passed since its creation)
    public boolean isExpired() {
        return System.currentTimeMillis() >= expiresAt;
    }
}
