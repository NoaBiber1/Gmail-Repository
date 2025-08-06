package com.advancedprog.memail.model.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.advancedprog.memail.model.entity.User;

import java.util.List;

@Dao
public interface UserDao {
    @Query("SELECT * FROM user")
    List<User> getAllUsers();

    @Query("SELECT * FROM user WHERE id = :id")
    User getUserById(String id);

    @Query("SELECT * FROM user WHERE username = :username")
    User getUserByUsername(String username);

    @Insert
    void insert(User... users);

    @Update
    void update(User... user);
}
