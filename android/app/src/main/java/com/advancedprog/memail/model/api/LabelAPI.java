package com.advancedprog.memail.model.api;

import android.util.Log;

import androidx.annotation.NonNull;
import androidx.lifecycle.MutableLiveData;

import com.advancedprog.memail.model.helpers.MeMailApplication;
import com.advancedprog.memail.model.dao.LabelDao;
import com.advancedprog.memail.model.entity.Label;
import com.advancedprog.memail.model.entity.Token;
import com.advancedprog.memail.model.route.LabelRoute;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

import java.util.concurrent.Executors;

public class LabelAPI {
    private final LabelDao dao;
    private final LabelRoute webServiceAPI;
    private final Executor executor;

    public LabelAPI(LabelDao dao) {
        this.dao = dao;
        Retrofit retrofit = MeMailApplication.getRetrofit();
        this.webServiceAPI = retrofit.create(LabelRoute.class);
        this.executor = MeMailApplication.getExecutor();
    }

    public void getAllLabels(String userId, Token token) {
        Call<List<Label>> call = webServiceAPI.getAllLabels(token.getAccessToken());

        call.enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<List<Label>> call, @NonNull Response<List<Label>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<Label> labels = response.body();

                    // Save to Room
                    Executors.newSingleThreadExecutor().execute(() -> {
                        dao.deleteAll();
                        dao.insertList(labels);
                    });
                }
            }

            @Override
            public void onFailure(@NonNull Call<List<Label>> call, @NonNull Throwable t) {
                Log.e("LabelAPI", "Failed to fetch labels", t);
            }
        });
    }

    public void getLabelById(String labelId, MutableLiveData<Label> labelData, Token token) {
        Call<Label> call = webServiceAPI.getLabelById(labelId, token.authHeader());
        call.enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<Label> call, @NonNull Response<Label> response) {
                if (!response.isSuccessful() || response.body() == null) {
                    System.out.println(response.message());
                    return;
                }
                labelData.postValue(response.body());
            }

            @Override
            public void onFailure(@NonNull Call<Label> call, @NonNull Throwable t) {
                System.out.println(t.getMessage());
            }
        });
    }

    public interface LabelCreateCallback {
        void onComplete(boolean success);
    }

    public void createLabel(String name, Token token, LabelCreateCallback callback) {
        Map<String, String> body = new HashMap<>();
        body.put("name", name);

        Call<Label> call = webServiceAPI.createLabel(body, token.authHeader());
        call.enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<Label> call, @NonNull Response<Label> response) {
                if (!response.isSuccessful() || response.body() == null) {
                    Log.e("LabelAPI", "Label creation failed: " + response.message());
                    callback.onComplete(false);
                    return;
                }
                callback.onComplete(true);

                executor.execute(() -> dao.insert(response.body()));
            }

            @Override
            public void onFailure(@NonNull Call<Label> call, @NonNull Throwable t) {
                Log.e("LabelAPI", "CreateLabel failed", t);
                callback.onComplete(false);
            }
        });
    }

    public void updateLabel(String labelId, Label label, String userId, Token token) {
        Call<Label> call = webServiceAPI.updateLabel(labelId, label, token.authHeader());
        call.enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<Label> call, @NonNull Response<Label> response) {
                if (!response.isSuccessful() || response.body() == null) {
                    System.out.println(response.message());
                    return;
                }
                executor.execute(() -> dao.update(response.body()));
            }

            @Override
            public void onFailure(@NonNull Call<Label> call, @NonNull Throwable t) {
                System.out.println(t.getMessage());
            }
        });
    }

    public void deleteLabel(String labelId, String userId, Token token) {
        Call<Void> call = webServiceAPI.deleteLabel(labelId, token.authHeader());
        call.enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<Void> call, @NonNull Response<Void> response) {
                if (!response.isSuccessful()) {
                    System.out.println(response.message());
                    return;
                }
                executor.execute(() -> dao.deleteLabelById(labelId));
            }

            @Override
            public void onFailure(@NonNull Call<Void> call, @NonNull Throwable t) {
                System.out.println(t.getMessage());
            }
        });
    }

    public void addLabelToMail(String mailId, String labelId, String token) {
        Map<String, String> body = new HashMap<>();
        body.put("labelId", labelId);
        Call<Void> call = webServiceAPI.addLabelToMail(mailId, body, token);
        call.enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<Void> call, @NonNull Response<Void> response) {
                if (!response.isSuccessful()) {
                    Log.e("Label", "Error: Couldn't add label to mail. " + response.message());
                }
            }

            @Override
            public void onFailure(@NonNull Call<Void> call, @NonNull Throwable t) {
                Log.e("Label", "Error: Couldn't add label to mail. " + t.getMessage());
            }
        });
    }

}