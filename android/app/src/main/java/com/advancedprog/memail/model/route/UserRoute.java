package com.advancedprog.memail.model.route;

import com.advancedprog.memail.model.entity.User;
import com.advancedprog.memail.model.helpers.ValidateMailSelection;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Path;

public interface UserRoute {
    @POST("users/")
    Call<Void> register(@Body User user);

    @POST("users/validate")
    Call<Void> isAddressTaken(@Body ValidateMailSelection vms);

    @GET("users/{id}")
    Call<User> getUserById(@Header("Authorization") String bearerToken, @Path("id") int id);
}
