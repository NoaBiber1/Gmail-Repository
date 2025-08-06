package com.advancedprog.memail.model.route;

import com.advancedprog.memail.model.entity.EnhancedMail;
import com.advancedprog.memail.model.entity.Mail;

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
import retrofit2.http.Query;

public interface MailRoute {

    //sends a mail
    @POST("mails/")
    Call<Mail> sendMail(@Header("Authorization") String bearerToken, @Body Map<String, Object> mailFields);


    //gets last 50 mails of the user
    @GET("mails/")
    Call<List<Mail>> getAllMails(
            @Header("Authorization") String bearerToken,
            @Query("folder") String folder,
            @Query("isSpam") Boolean isSpam,
            @Query("isFavorite") Boolean isFavorite,
            @Query("sender") String senderId,
            @Query("labelId") String labelId
    );

    //advanced search
    @GET("mails/advanced")
    Call<List<Mail>> getAdvancedMails(
            @Header("Authorization") String bearerToken,
            @Query("folder") String folder,
            @Query("isSpam") Boolean isSpam,
            @Query("isFavorite") Boolean isFavorite,
            @Query("sender") String senderId,
            @Query("receiver") String receiverEmail,
            @Query("subject") String subject,
            @Query("includes") String includes,
            @Query("excludes") String excludes
    );

    //get 50 mails which belongs to the label
    @GET("mails/label/{labelId}")
    Call<List<Mail>> getMailsForLabel(
            @Header("Authorization") String bearerToken,
            @Path("labelId") String labelId,
            @Query("folder") String folder,
            @Query("isSpam") Boolean isSpam,
            @Query("isFavorite") Boolean isFavorite,
            @Query("sender") String senderId,
            @Query("receiver") String receiverEmail
    );

    //returns an enhanced mail (mail with sender and receiver info) for the given mail id
    @GET("mails/{id}")
    Call<EnhancedMail> getMailById(@Header("Authorization") String bearerToken, @Path("id") String id);

    //updates a mail's title and content
    @PATCH("mails/{id}")
    Call<Void> updateMail(
            @Header("Authorization") String bearerToken,
            @Path("id") String id,
            @Body Mail mail
    );

    //deletes the mail with the given id
    @DELETE("mails/{id}")
    Call<Void> deleteMail(@Header("Authorization") String bearerToken, @Path("id") String id);

    //return mails which contain the given query in their title/content/sender name/receiver name
    @GET("mails/search/{query}")
    Call<List<Mail>> searchMails(
            @Header("Authorization") String bearerToken,
            @Path("query") String query,
            @Query("labelId") String labelId
    );

    @PATCH("mails/{id}/isRead")
    Call<Mail> setReadStatus(
            @Header("Authorization") String bearerToken,
            @Path("id") String id,
            @Body Mail mail
    );

    @POST("mails/{id}/spam")
    Call<Void> markAsSpam(@Header("Authorization") String bearerToken, @Path("id") String id);

    @POST("mails/{id}/unspam")
    Call<Void> unmarkAsSpam(@Header("Authorization") String bearerToken, @Path("id") String id);

    @POST("mails/{id}/favorite")
    Call<Void> markAsFavorite(@Header("Authorization") String bearerToken, @Path("id") String id);

    @POST("mails/{id}/unfavorite")
    Call<Void> unmarkAsFavorite(@Header("Authorization") String bearerToken, @Path("id") String id);
}
