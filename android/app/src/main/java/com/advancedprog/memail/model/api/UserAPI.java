package com.advancedprog.memail.model.api;

import android.util.Log;

import androidx.annotation.NonNull;

import com.advancedprog.memail.model.helpers.MeMailApplication;
import com.advancedprog.memail.model.entity.User;
import com.advancedprog.memail.model.route.UserRoute;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class UserAPI {
    private final UserRoute webServiceAPI;

    public UserAPI() {
        this.webServiceAPI = MeMailApplication.getRetrofit().create(UserRoute.class);
    }

    public void register(User user) {
        Call<Void> call = webServiceAPI.register(user);
        call.enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<Void> call, @NonNull Response<Void> response) {
                if(!response.isSuccessful()) {
                    Log.e("Register", response.message());
                    return;
                }
                Log.i("Register", "Success");
            }

            @Override
            public void onFailure(@NonNull Call<Void> call, @NonNull Throwable t) {
                System.out.println(t.getMessage());
            }
        });
    }

    public static UserAPI getUserAPI() {
        return new UserAPI();
    }
}
