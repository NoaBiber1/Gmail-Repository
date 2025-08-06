package com.advancedprog.memail.model.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.advancedprog.memail.model.entity.Label;

import java.util.List;

    @Dao
    public interface LabelDao {
        @Query("SELECT * FROM Label WHERE userId = :userId")
        LiveData<List<Label>> getAllLabels(String userId);

        @Query("SELECT * FROM Label WHERE id = :id")
        LiveData<Label> getLabelByID(int id);

        @Insert
        void insert(Label... labels);

        @Update
        void update(Label... labels);

        @Query("UPDATE Label SET name = :name WHERE id = :id")
        void updateLabelById(int id, String name);

        @Delete
        void delete(Label label);

        @Query("DELETE FROM Label WHERE id = :id")
        void deleteLabelById(int id);

        //Delete all labels from the Room
        @Query("DELETE FROM Label")
        void deleteAll();

        //Add all labels to the Room
        @Insert
        void insertList(List<Label> labels);

    }