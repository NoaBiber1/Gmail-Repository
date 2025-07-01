package com.advancedprog.memail.model.api;

import androidx.lifecycle.MutableLiveData;

import com.advancedprog.memail.MeMailApplication;
import com.advancedprog.memail.model.dao.LabelDao;
import com.advancedprog.memail.model.entity.Label;

import java.util.List;

public class LabelAPI {
    private MutableLiveData<List<Label>> labelListData;
    private LabelDao dao;
    Retrofit retrofit;
    WebServiceAPI webServiceAPI;

    public LabelAPI(MutableLiveData<List<Label>> labelListData, LabelDao dao){
        this.labelListData = labelListData;
        this.dao = dao;

        retrofit = MeMailApplication.getRetrofit();
        webServiceAPI = retrofit.create(WebServiceAPI.class);
    }

    public void get() {
        Call<List<Label>> call = webServiceAPI.getPosts();
    }
}
