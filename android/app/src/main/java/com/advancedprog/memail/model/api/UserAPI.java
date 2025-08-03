package com.advancedprog.memail.model.api;

import android.util.Log;

import androidx.annotation.NonNull;
import androidx.lifecycle.MutableLiveData;

import com.advancedprog.memail.MeMailApplication;
import com.advancedprog.memail.model.entity.User;
import com.advancedprog.memail.model.helpers.ValidateMailSelection;
import com.advancedprog.memail.model.route.UserRoute;

import java.util.concurrent.Executor;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class UserAPI {
    private final UserRoute webServiceAPI;
    private final MutableLiveData<Boolean> isTakenData;
    private final Executor executor;

    public UserAPI(MutableLiveData<Boolean> isTakenData) {
        this.isTakenData = isTakenData;
        this.webServiceAPI = MeMailApplication.getRetrofit().create(UserRoute.class);
        this.executor = MeMailApplication.getExecutor();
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

    public void isAddressTaken(ValidateMailSelection vms) {
        Call<Void> call = webServiceAPI.isAddressTaken(vms);
        call.enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<Void> call, @NonNull Response<Void> response) {
                //address is already taken scenario
                if(!response.isSuccessful()) {
                    executor.execute(() -> isTakenData.postValue(true));
                    return;
                }
                executor.execute(() -> isTakenData.postValue(false));
            }

            @Override
            public void onFailure(@NonNull Call<Void> call, @NonNull Throwable t) {
                System.out.println(t.getMessage());
            }
        });
    }

    public static UserAPI getUserAPI() {
        return new UserAPI(new MutableLiveData<>(false));
    }

    public Boolean isTaken() {
        return isTakenData.getValue();
    }
}
