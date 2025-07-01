package com.advancedprog.memail;

import android.app.Application;
import android.content.Context;

public class MeMailApplication extends Application {
    private static MeMailApplication contextDummy;

    @Override
    public void onCreate() {
        super.onCreate();
        contextDummy = this;
        //TODO: init room DB (and repos if necessary)
    }

    //returns the App's context
    public static Context appContext() {
        return contextDummy.getApplicationContext();
    }
}
