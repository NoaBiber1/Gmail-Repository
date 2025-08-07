package com.advancedprog.memail.model.api;

import androidx.lifecycle.MutableLiveData;

import com.advancedprog.memail.MeMailApplication;
import com.advancedprog.memail.model.dao.DraftDao;
import com.advancedprog.memail.model.entity.Draft;
import com.advancedprog.memail.model.entity.Token;
import com.advancedprog.memail.model.route.DraftRoute;

import java.util.List;
import java.util.concurrent.Executor;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class DraftAPI {
    private final MutableLiveData<List<Draft>> draftListData;
    private final DraftDao dao;
    private final DraftRoute webServiceAPI;
    private final Executor executor;

    public DraftAPI(MutableLiveData<List<Draft>> draftListData, DraftDao dao) {
        this.draftListData = draftListData;
        this.dao = dao;
        this.webServiceAPI = MeMailApplication.getRetrofit().create(DraftRoute.class);
        this.executor = MeMailApplication.getExecutor();
    }

    public void createDraft(Draft draft, Token token) {
        Call<Draft> call = webServiceAPI.createDraft(draft, token.authHeader());
        call.enqueue(new Callback<>() {
            @Override
            public void onResponse(Call<Draft> call, Response<Draft> response) {
                if (!response.isSuccessful() || response.body() == null) {
                    System.out.println(response.message());
                    return;
                }
                executor.execute(() -> {
                    dao.insert(response.body());
                    List<Draft> updated = dao.getDraftsBySender(token.getOwnerId());
                    draftListData.postValue(updated);
                });
            }

            @Override
            public void onFailure(Call<Draft> call, Throwable t) {
                System.out.println(t.getMessage());
            }
        });
    }

    public void updateDraft(String id, Draft draft, Token token) {
        Call<Draft> call = webServiceAPI.updateDraft(id, draft, token.authHeader());
        call.enqueue(new Callback<>() {
            @Override
            public void onResponse(Call<Draft> call, Response<Draft> response) {
                if (!response.isSuccessful() || response.body() == null) {
                    System.out.println(response.message());
                    return;
                }
                executor.execute(() -> {
                    dao.update(response.body());
                    List<Draft> updated = dao.getDraftsBySender(token.getOwnerId());
                    draftListData.postValue(updated);
                });
            }

            @Override
            public void onFailure(Call<Draft> call, Throwable t) {
                System.out.println(t.getMessage());
            }
        });
    }

    public void getDraftById(String id, MutableLiveData<Draft> draftData, Token token) {
        Call<Draft> call = webServiceAPI.getDraftById(id, token.authHeader());
        call.enqueue(new Callback<>() {
            @Override
            public void onResponse(Call<Draft> call, Response<Draft> response) {
                if (!response.isSuccessful() || response.body() == null) {
                    System.out.println(response.message());
                    return;
                }
                draftData.postValue(response.body());
            }

            @Override
            public void onFailure(Call<Draft> call, Throwable t) {
                System.out.println(t.getMessage());
            }
        });
    }

    public void deleteDraft(String id, Token token) {
        Call<Void> call = webServiceAPI.deleteDraft(id, token.authHeader());
        call.enqueue(new Callback<>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (!response.isSuccessful()) {
                    System.out.println(response.message());
                    return;
                }
                executor.execute(() -> {
                    dao.deleteDraft(id);
                    List<Draft> updated = dao.getDraftsBySender(token.getOwnerId());
                    draftListData.postValue(updated);
                });
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                System.out.println(t.getMessage());
            }
        });
    }

    public void getAllDrafts(Token token) {
        Call<List<Draft>> call = webServiceAPI.getAllDrafts(token.authHeader());
        call.enqueue(new Callback<>() {
            @Override
            public void onResponse(Call<List<Draft>> call, Response<List<Draft>> response) {
                if (!response.isSuccessful() || response.body() == null) {
                    System.out.println(response.message());
                    return;
                }
                executor.execute(() -> {
                    dao.insert(response.body());
                    List<Draft> updated = dao.getDraftsBySender(token.getOwnerId());
                    draftListData.postValue(updated);
                });
            }

            @Override
            public void onFailure(Call<List<Draft>> call, Throwable t) {
                System.out.println(t.getMessage());
            }
        });
    }
}