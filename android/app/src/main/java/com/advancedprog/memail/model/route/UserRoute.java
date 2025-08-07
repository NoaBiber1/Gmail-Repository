package com.advancedprog.memail.model.route;

import com.advancedprog.memail.model.entity.User;
import com.advancedprog.memail.model.helpers.ValidateMailSelection;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface UserRoute {
    @POST("users/")
    Call<Void> register(@Body User user);

    @POST("users/validate")
    Call<Void> isAddressTaken(@Body ValidateMailSelection vms);
}
