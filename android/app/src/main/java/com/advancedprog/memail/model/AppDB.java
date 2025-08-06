package com.advancedprog.memail.model;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;

import com.advancedprog.memail.MeMailApplication;
import com.advancedprog.memail.model.dao.DraftDao;
import com.advancedprog.memail.model.dao.LabelDao;
import com.advancedprog.memail.model.dao.MailDao;
import com.advancedprog.memail.model.dao.TokenDao;
import com.advancedprog.memail.model.dao.UserDao;
import com.advancedprog.memail.model.entity.Draft;
import com.advancedprog.memail.model.entity.Label;
import com.advancedprog.memail.model.entity.Mail;
import com.advancedprog.memail.model.entity.Token;
import com.advancedprog.memail.model.entity.User;
import com.advancedprog.memail.model.helpers.Converters;

@Database(entities = {User.class, Mail.class, Label.class, Draft.class, Token.class}, version = 2)
@TypeConverters({Converters.class})

public abstract class AppDB extends RoomDatabase {
    private static AppDB INSTANCE;

    //Dao getters
    public abstract UserDao userDao();
    public abstract MailDao mailDao();
    public abstract LabelDao labelDao();
    public abstract DraftDao draftDao();
    public abstract TokenDao tokenDao();


    //returns the single AppDB object if it exists, otherwise creates it.
    public static AppDB getInstance() {
        //instance doesn't exist scenario
        if (INSTANCE == null) {
            INSTANCE = Room.databaseBuilder(
                            MeMailApplication.appContext(),
                            AppDB.class,
                            "memail.db"
                    )
                    .allowMainThreadQueries()
                    .fallbackToDestructiveMigration()
                    .build();
        }
        return INSTANCE;
    }
}
