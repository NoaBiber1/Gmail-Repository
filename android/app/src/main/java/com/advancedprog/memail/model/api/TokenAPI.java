package com.advancedprog.memail.model.api;

import android.util.Log;

import androidx.annotation.NonNull;
import androidx.lifecycle.MutableLiveData;

import com.advancedprog.memail.MeMailApplication;
import com.advancedprog.memail.model.dao.TokenDao;
import com.advancedprog.memail.model.entity.Token;
import com.advancedprog.memail.model.entity.User;
import com.advancedprog.memail.model.route.TokenRoute;
import com.google.gson.annotations.SerializedName;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class TokenAPI {
    private final MutableLiveData<Token> tokenData;
    private final TokenDao tokenDao;
    private final TokenRoute webServiceAPI;
    private final Executor executor;

    public TokenAPI(MutableLiveData<Token> tokenData, TokenDao tokenDao) {
        this.tokenData = tokenData;
        this.tokenDao = tokenDao;
        this.webServiceAPI = MeMailApplication.getRetrofit().create(TokenRoute.class);
        this.executor = MeMailApplication.getExecutor();
    }

    public void login(User user) {
        Map<String, String> loginData = new HashMap<>();
        loginData.put("username", user.getUsername());
        loginData.put("password", user.getPassword());

        Call<Token> call = webServiceAPI.login(loginData);
        call.enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<Token> call, @NonNull Response<Token> response) {
                executor.execute(() -> {
                    if (!response.isSuccessful()) {
                        Log.e("Login", "Error: login failed. " + response.message());
                    }
                    long hourMs = 3600000;
                    long currTimeMs = System.currentTimeMillis();
                    long expiration = currTimeMs + hourMs;
                    if(response.body() == null) {
                        return;
                    }
                    Token token = new Token(response.body().getId(), response.body().getAccessToken(), user.getId(), expiration);
                    tokenDao.deleteExpiredTokens(System.currentTimeMillis());
                    tokenDao.insert(token);
                    tokenData.postValue(token);
                });
            }

            @Override
            public void onFailure(@NonNull Call<Token> call, @NonNull Throwable t) {
                if(t.getMessage() == null) {
                    return;
                }
                Log.e("Token", t.getMessage());
            }
        });
    }

    public void logout(String accessTokenBearer) {
        Call<Void> call = webServiceAPI.logout(accessTokenBearer);
        call.enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<Void> call, @NonNull Response<Void> response) {
                executor.execute(() -> {
                    Token token;
                    //clears expired tokens
                    tokenDao.deleteExpiredTokens(System.currentTimeMillis());
                    //finds the logging out user's token object and deletes his tokens
                    token = tokenDao.getTokenByTokenStr(accessTokenBearer);
                    //user has a token scenario
                    if (token != null) {
                        tokenDao.clearUserTokens(token.getOwnerId());
                    }
                });
            }

            @Override
            public void onFailure(@NonNull Call<Void> call, @NonNull Throwable t) {}
        });
    }
}
