package com.advancedprog.memail.model.route;

import com.advancedprog.memail.model.entity.Label;

import java.util.List;
import java.util.Map;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.PATCH;
import retrofit2.http.POST;
import retrofit2.http.Path;

public interface LabelRoute {

    //Get all labels for user
    @GET("labels/")
    Call<List<Label>> getAllLabels(@Header("Authorization") String token);

    //Get a label by ID
    @GET("labels/{id}")
    Call<Label> getLabelById(@Path("id") int id, @Header("Authorization") String token);

    //Create a new label
    @POST("labels")
    Call<Label> createLabel(@Body Map<String, String> body, @Header("Authorization") String authHeader);

    //Update label
    @PATCH("labels/{id}")
    Call<Label> updateLabel(@Path("id") int id, @Body Label label, @Header("Authorization") String token);

    //Delete label
    @DELETE("labels/{id}")
    Call<Void> deleteLabel(@Path("id") int id, @Header("Authorization") String token);

    //Assign mail to label
    @POST("labels/{id}/labels")
    Call<Void> addLabelToMail(@Path("id") int mailId, @Body Label label, @Header("Authorization") String token);

    //Remove label from mail
    @DELETE("labels/{id}/labels/{labelId}")
    Call<Void> removeLabelFromMail(@Path("id") int mailId, @Path("labelId") int labelId, @Header("Authorization") String token);
}
