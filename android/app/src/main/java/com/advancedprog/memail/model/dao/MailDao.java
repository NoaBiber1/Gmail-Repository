package com.advancedprog.memail.model.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.advancedprog.memail.model.entity.Mail;

import java.util.List;

@Dao
public interface MailDao {

    @Query("SELECT * FROM Mail WHERE sender = :userId OR receiver = :userId ORDER BY time DESC")
    LiveData<List<Mail>> getMailsForUser(int userId);

    @Query("SELECT * FROM Mail WHERE  id = :id")
    Mail getMailByID(int id);

    @Query("SELECT * FROM Mail WHERE isSpam = true AND (sender = :userId OR receiver = :userId) ORDER BY time DESC")
    LiveData<List<Mail>> getSpamMailsForUser(int userId);

    @Query("SELECT * FROM Mail WHERE isFavorite = true AND (sender = :userId OR receiver = :userId) ORDER BY time DESC")
    LiveData<List<Mail>> getFavoriteMailsForUser(int userId);

    @Query("SELECT * FROM Mail WHERE receiver = :userId ORDER BY time DESC")
    LiveData<List<Mail>> getInboxForUser(int userId);

    @Query("SELECT * FROM Mail WHERE sender = :userId ORDER BY time DESC")
    LiveData<List<Mail>> getSentForUser(int userId);

    @Query("SELECT * FROM Mail WHERE ',' || labels || ',' LIKE '%,' || :labelId || ',%' ORDER BY time DESC")
    LiveData<List<Mail>> getAllMailsForLabel(int labelId);

    @Insert
    void insert(Mail... mails);

    @Update
    void update(Mail... mails);

    @Query("UPDATE Mail SET title = :title, content = :content WHERE id = :id")
    void updateMailById(int id, String title, String content);

    @Delete
    void delete(Mail mail);

    @Query("DELETE FROM Mail WHERE id = :id")
    void deleteById(int id);

}