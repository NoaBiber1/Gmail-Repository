package com.advancedprog.memail.model.route;

import com.advancedprog.memail.model.entity.Token;
import com.advancedprog.memail.model.entity.User;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.POST;
import java.util.Map;

public interface TokenRoute {
    @POST("tokens/")
    Call<Token> login(@Body Map<String, String> loginData);

    //string should be "Bearer " + token to make the server request work
    @POST("tokens/logout")
    Call<Void> logout(@Header("Authorization") String bearerToken);
}
