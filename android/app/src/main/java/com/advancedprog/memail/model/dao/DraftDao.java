package com.advancedprog.memail.model.dao;

import androidx.lifecycle.LiveData;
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
    LiveData<List<Draft>> getAllDrafts();

    @Query("SELECT * FROM draft WHERE id = :id")
    LiveData<Draft> getDraftById(int id);

    @Query("SELECT * FROM draft WHERE sender = :sender")
    LiveData<List<Draft>> getDraftsBySender(int sender);

    @Query("DELETE FROM draft WHERE id = :id")
    void deleteDraft(int id);

    @Insert
    void insert(Draft... drafts);

    @Update
    void update(Draft... drafts);

    @Delete
    void delete(Draft... drafts);
}
