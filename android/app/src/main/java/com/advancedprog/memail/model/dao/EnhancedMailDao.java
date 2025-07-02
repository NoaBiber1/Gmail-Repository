package com.advancedprog.memail.model.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.advancedprog.memail.model.entity.EnhancedMail;

@Dao
public interface EnhancedMailDao {

    @Query("SELECT * FROM EnhancedMail WHERE id = :id LIMIT 1")
    EnhancedMail getEnhancedMailById(int id);

    @Insert
    void insert(EnhancedMail... enhancedMails);

    @Update
    void update(EnhancedMail... enhancedMails);

    @Delete
    void delete(EnhancedMail... enhancedMails);
}
