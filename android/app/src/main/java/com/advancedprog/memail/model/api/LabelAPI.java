package com.advancedprog.memail.model.api;

import androidx.lifecycle.MutableLiveData;

import com.advancedprog.memail.MeMailApplication;
import com.advancedprog.memail.model.auth.AuthManager;
import com.advancedprog.memail.model.dao.LabelDao;
import com.advancedprog.memail.model.entity.Label;
import com.advancedprog.memail.model.route.LabelRoute;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class LabelAPI {
    private MutableLiveData<List<Label>> labelListData;
    private LabelDao dao;
    private LabelRoute webServiceAPI;

    public LabelAPI(MutableLiveData<List<Label>> labelListData, LabelDao dao) {
        this.labelListData = labelListData;
        this.dao = dao;

        Retrofit retrofit = MeMailApplication.getRetrofit();
        this.webServiceAPI = retrofit.create(LabelRoute.class);
    }

    public void getAllLabels(int userId) {
        String token = "Bearer " + AuthManager.getJwtToken();

        Call<List<Label>> call = webServiceAPI.getAllLabels(token);
        call.enqueue(new Callback<List<Label>>() {
            @Override
            public void onResponse(Call<List<Label>> call, Response<List<Label>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    new Thread(() -> {
                        dao.deleteAll();
                        dao.insertList(response.body());
                        List<Label> updated = dao.getAllLabels(userId);
                        labelListData.postValue(updated);
                    }).start();
                }
            }

            @Override
            public void onFailure(Call<List<Label>> call, Throwable t) {
                System.out.println(t.getMessage());
            }
        });
    }

    public void getLabelById(int labelId, MutableLiveData<Label> labelData) {
        String token = "Bearer " + AuthManager.getJwtToken();

        Call<Label> call = webServiceAPI.getLabelById(labelId, token);
        call.enqueue(new Callback<Label>() {
            @Override
            public void onResponse(Call<Label> call, Response<Label> response) {
                if (response.isSuccessful() && response.body() != null) {
                    labelData.postValue(response.body());
                }
            }

            @Override
            public void onFailure(Call<Label> call, Throwable t) {
                System.out.println(t.getMessage());
            }
        });
    }

    public void createLabel(Label label, int userId) {
        String token = "Bearer " + AuthManager.getJwtToken();

        Call<Label> call = webServiceAPI.createLabel(label, token);
        call.enqueue(new Callback<Label>() {
            @Override
            public void onResponse(Call<Label> call, Response<Label> response) {
                if (response.isSuccessful() && response.body() != null) {
                    new Thread(() -> {
                        dao.insert(response.body());
                        List<Label> updated = dao.getAllLabels(userId);
                        labelListData.postValue(updated);
                    }).start();
                }
            }

            @Override
            public void onFailure(Call<Label> call, Throwable t) {
                System.out.println(t.getMessage());
            }
        });
    }

    public void updateLabel(int labelId, Label label, int userId) {
        String token = "Bearer " + AuthManager.getJwtToken();

        Call<Label> call = webServiceAPI.updateLabel(labelId, label, token);
        call.enqueue(new Callback<Label>() {
            @Override
            public void onResponse(Call<Label> call, Response<Label> response) {
                if (response.isSuccessful() && response.body() != null) {
                    new Thread(() -> {
                        dao.update(response.body());
                        List<Label> updated = dao.getAllLabels(userId);
                        labelListData.postValue(updated);
                    }).start();
                }
            }

            @Override
            public void onFailure(Call<Label> call, Throwable t) {
                System.out.println(t.getMessage());
            }
        });
    }

    public void deleteLabel(int labelId, int userId) {
        String token = "Bearer " + AuthManager.getJwtToken();

        Call<Void> call = webServiceAPI.deleteLabel(labelId, token);
        call.enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (response.isSuccessful()) {
                    new Thread(() -> {
                        dao.deleteLabelById(labelId);
                        List<Label> updated = dao.getAllLabels(userId);
                        labelListData.postValue(updated);
                    }).start();
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                System.out.println(t.getMessage());
            }
        });
    }

    public void addLabelToMail(int mailId, Label label, int userId) {
        String token = "Bearer " + AuthManager.getJwtToken();

        Call<Void> call = webServiceAPI.addLabelToMail(mailId, label, token);
        call.enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (response.isSuccessful()) {
                    getAllLabels(userId);
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                System.out.println(t.getMessage());
            }
        });
    }

    public void removeLabelFromMail(int mailId, int labelId, int userId) {
        String token = "Bearer " + AuthManager.getJwtToken();

        Call<Void> call = webServiceAPI.removeLabelFromMail(mailId, labelId, token);
        call.enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (response.isSuccessful()) {
                    getAllLabels(userId);
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                System.out.println(t.getMessage());
            }
        });
    }
}