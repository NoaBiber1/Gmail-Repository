package com.advancedprog.memail;

import android.app.Application;
import android.content.Context;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class MeMailApplication extends Application {
    private static MeMailApplication contextDummy;
    private static Retrofit retrofit;

    @Override
    public void onCreate() {
        super.onCreate();
        contextDummy = this;

        retrofit = new Retrofit.Builder()
                .baseUrl(contextDummy.getString(R.string.BaseUrl))
                .addConverterFactory(GsonConverterFactory.create())
                .build();
    }

    //returns the App's context
    public static Context appContext() {
        return contextDummy.getApplicationContext();
    }

    public static Retrofit getRetrofit() {
        return retrofit;
    }


}
