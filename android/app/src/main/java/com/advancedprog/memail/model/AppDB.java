package com.advancedprog.memail.model;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;

import com.advancedprog.memail.model.helpers.MeMailApplication;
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

@Database(entities = {User.class, Mail.class, Label.class, Draft.class, Token.class}, version = 7)
@TypeConverters({Converters.class})
public abstract class AppDB extends RoomDatabase {
    private static AppDB INSTANCE;

    public abstract UserDao userDao();
    public abstract MailDao mailDao();
    public abstract LabelDao labelDao();
    public abstract DraftDao draftDao();
    public abstract TokenDao tokenDao();

    public static AppDB getInstance() {
        if (INSTANCE == null) {
            INSTANCE = Room.databaseBuilder(
                            MeMailApplication.appContext(),
                            AppDB.class,
                            "memail.db"
                    )
                    .fallbackToDestructiveMigration()
                    .allowMainThreadQueries()
                    .fallbackToDestructiveMigration()
                    .build();
        }
        return INSTANCE;
    }
}