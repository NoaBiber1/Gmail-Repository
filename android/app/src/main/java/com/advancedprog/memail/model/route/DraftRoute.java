package com.advancedprog.memail.model.route;

import com.advancedprog.memail.model.entity.Draft;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.PUT;
import retrofit2.http.POST;
import retrofit2.http.Path;

public interface DraftRoute {
    @POST("drafts/")
    Call<Draft> createDraft(@Body Draft draft, @Header("Authorization") String token);

    @PUT("drafts/{id}")
    Call<Draft> updateDraft(@Path("id") String id, @Body Draft draft, @Header("Authorization") String token);

    @GET("drafts/{id}")
    Call<Draft> getDraftById(@Path("id") String id, @Header("Authorization") String token);

    @DELETE("drafts/{id}")
    Call<Void> deleteDraft(@Path("id") String id, @Header("Authorization") String token);

    @GET("drafts/")
    Call<List<Draft>> getAllDrafts(@Header("Authorization") String token);
}