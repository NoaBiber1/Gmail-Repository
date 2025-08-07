package com.advancedprog.memail.model.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.advancedprog.memail.model.entity.Draft;

import java.util.List;

@Dao
public interface DraftDao {
    @Query("SELECT * FROM draft")
    List<Draft> getAllDrafts();

    @Query("SELECT * FROM draft WHERE id = :id")
    Draft getDraftById(String id);

    @Query("SELECT * FROM draft WHERE sender = :sender")
    List<Draft> getDraftsBySender(String sender);

    @Query("DELETE FROM draft WHERE id = :id")
    void deleteDraft(String id);

    @Insert
    void insert(Draft... drafts);

    @Insert
    void insert(List<Draft> drafts);

    @Update
    void update(Draft... drafts);

    @Delete
    void delete(Draft... drafts);
}
