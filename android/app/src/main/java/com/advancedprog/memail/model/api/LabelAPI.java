package com.advancedprog.memail.model.api;

import androidx.lifecycle.MutableLiveData;

import com.advancedprog.memail.MeMailApplication;
import com.advancedprog.memail.model.dao.LabelDao;
import com.advancedprog.memail.model.entity.Label;
import com.advancedprog.memail.model.entity.Token;
import com.advancedprog.memail.model.route.LabelRoute;

import java.util.List;
import java.util.concurrent.Executor;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class LabelAPI {
    private final MutableLiveData<List<Label>> labelListData;
    private final LabelDao dao;
    private final LabelRoute webServiceAPI;
    private final Executor executor;

    public LabelAPI(MutableLiveData<List<Label>> labelListData, LabelDao dao, Executor executor) {
        this.labelListData = labelListData;
        this.dao = dao;
        Retrofit retrofit = MeMailApplication.getRetrofit();
        this.webServiceAPI = retrofit.create(LabelRoute.class);
        this.executor = executor;
    }

    public void getAllLabels(int userId, Token token) {
        Call<List<Label>> call = webServiceAPI.getAllLabels(token.authHeader());
        call.enqueue(new Callback<>() {
            @Override
            public void onResponse(Call<List<Label>> call, Response<List<Label>> response) {
                if (!response.isSuccessful() || response.body() == null) {
                    System.out.println(response.message());
                    return;
                }
                executor.execute(() -> {
                    dao.deleteAll();
                    dao.insertList(response.body());
                    List<Label> updated = dao.getAllLabels(userId);
                    labelListData.postValue(updated);
                });
            }
            @Override
            public void onFailure(Call<List<Label>> call, Throwable t) {
                System.out.println(t.getMessage());
            }
        });
    }

    public void getLabelById(int labelId, MutableLiveData<Label> labelData, Token token) {
        Call<Label> call = webServiceAPI.getLabelById(labelId, token.authHeader());
        call.enqueue(new Callback<>() {
            @Override
            public void onResponse(Call<Label> call, Response<Label> response) {
                if (!response.isSuccessful() || response.body() == null) {
                    System.out.println(response.message());
                    return;
                }
                labelData.postValue(response.body());
            }
            @Override
            public void onFailure(Call<Label> call, Throwable t) {
                System.out.println(t.getMessage());
            }
        });
    }

    public void createLabel(Label label, int userId, Token token) {
        Call<Label> call = webServiceAPI.createLabel(label, token.authHeader());
        call.enqueue(new Callback<>() {
            @Override
            public void onResponse(Call<Label> call, Response<Label> response) {
                if (!response.isSuccessful() || response.body() == null) {
                    System.out.println(response.message());
                    return;
                }
                executor.execute(() -> {
                    dao.insert(response.body());
                    List<Label> updated = dao.getAllLabels(userId);
                    labelListData.postValue(updated);
                });
            }
            @Override
            public void onFailure(Call<Label> call, Throwable t) {
                System.out.println(t.getMessage());
            }
        });
    }

    public void updateLabel(int labelId, Label label, int userId, Token token) {
        Call<Label> call = webServiceAPI.updateLabel(labelId, label, token.authHeader());
        call.enqueue(new Callback<>() {
            @Override
            public void onResponse(Call<Label> call, Response<Label> response) {
                if (!response.isSuccessful() || response.body() == null) {
                    System.out.println(response.message());
                    return;
                }
                executor.execute(() -> {
                    dao.update(response.body());
                    List<Label> updated = dao.getAllLabels(userId);
                    labelListData.postValue(updated);
                });
            }
            @Override
            public void onFailure(Call<Label> call, Throwable t) {
                System.out.println(t.getMessage());
            }
        });
    }

    public void deleteLabel(int labelId, int userId, Token token) {
        Call<Void> call = webServiceAPI.deleteLabel(labelId, token.authHeader());
        call.enqueue(new Callback<>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (!response.isSuccessful()) {
                    System.out.println(response.message());
                    return;
                }
                executor.execute(() -> {
                    dao.deleteLabelById(labelId);
                    List<Label> updated = dao.getAllLabels(userId);
                    labelListData.postValue(updated);
                });
            }
            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                System.out.println(t.getMessage());
            }
        });
    }

    public void addLabelToMail(int mailId, Label label, int userId, Token token) {
        Call<Void> call = webServiceAPI.addLabelToMail(mailId, label, token.authHeader());
        call.enqueue(new Callback<>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (!response.isSuccessful()) {
                    System.out.println(response.message());
                    return;
                }
                getAllLabels(userId, token);
            }
            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                System.out.println(t.getMessage());
            }
        });
    }

    public void removeLabelFromMail(int mailId, int labelId, int userId, Token token) {
        Call<Void> call = webServiceAPI.removeLabelFromMail(mailId, labelId, token.authHeader());
        call.enqueue(new Callback<>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (!response.isSuccessful()) {
                    System.out.println(response.message());
                    return;
                }
                getAllLabels(userId, token);
            }
            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                System.out.println(t.getMessage());
            }
        });
    }
}