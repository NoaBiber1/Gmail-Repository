package com.advancedprog.memail.model.dao;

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
    List<Mail> getMailsForUser(String userId);

    @Query("SELECT * FROM Mail WHERE  id = :id")
    Mail getMailByID(String id);

    @Query("SELECT * FROM Mail WHERE isSpam = true AND (sender = :userId OR receiver = :userId) ORDER BY time DESC")
    List<Mail> getSpamMailsForUser(String userId);

    @Query("SELECT * FROM Mail WHERE isFavorite = true AND (sender = :userId OR receiver = :userId) ORDER BY time DESC")
    List<Mail> getFavoriteMailsForUser(String userId);

    @Query("SELECT * FROM Mail WHERE receiver = :userId ORDER BY time DESC")
    List<Mail> getInboxForUser(String userId);

    @Query("SELECT * FROM Mail WHERE sender = :userId ORDER BY time DESC")
    List<Mail> getSentForUser(String userId);

    @Query("SELECT * FROM Mail WHERE label = :labelId")
    List<Mail> getAllMailsForLabel(String labelId);

    @Query("DELETE FROM Mail")
    void clear();

    @Insert
    void insert(Mail... mails);

    @Insert
    void insert(List<Mail> mails);

    @Update
    void update(Mail... mails);

    @Query("UPDATE Mail SET title = :title, content = :content WHERE id = :id")
    void updateMailById(String id, String title, String content);

    @Delete
    void delete(Mail mail);

    @Query("DELETE FROM Mail WHERE id = :id")
    void deleteById(String id);

}