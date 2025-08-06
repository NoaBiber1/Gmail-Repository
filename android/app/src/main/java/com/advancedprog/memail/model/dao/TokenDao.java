package com.advancedprog.memail.model.dao;

import static androidx.room.OnConflictStrategy.REPLACE;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.advancedprog.memail.model.entity.Token;

@Dao
public interface TokenDao {
    @Query("SELECT * FROM token WHERE ownerId = :userId LIMIT 1")
    Token getTokenByUserId(String userId);

    @Query("SELECT * FROM token WHERE accessToken = :accessToken LIMIT 1")
    Token getTokenByTokenStr(String accessToken);

    @Query("DELETE FROM token WHERE expiresAt < :currTime")
    void deleteExpiredTokens(long currTime);

    //when a user logs out we want to delete all his tokens
    @Query("DELETE FROM token WHERE ownerId = :ownerId")
    void clearUserTokens(String ownerId);

    @Insert(onConflict = REPLACE)
    void insert(Token... tokens);

    @Update
    void update(Token... tokens);

    @Delete
    void delete(Token... tokens);
}
