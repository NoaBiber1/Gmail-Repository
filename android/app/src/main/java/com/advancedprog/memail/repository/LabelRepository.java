package com.advancedprog.memail.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.advancedprog.memail.model.AppDB;
import com.advancedprog.memail.model.api.LabelAPI;
import com.advancedprog.memail.model.dao.LabelDao;
import com.advancedprog.memail.model.entity.Label;
import com.advancedprog.memail.model.entity.Token;

import java.util.List;

public class LabelRepository {
    private LabelDao dao;
    private MutableLiveData<List<Label>> labelListData;
    private LabelAPI api;

    public LabelRepository(){
        AppDB db = AppDB.getInstance();
        this.dao = db.labelDao();
        this.labelListData = new MutableLiveData<List<Label>>();
        this.api = new LabelAPI(labelListData, dao);
    }

    public LiveData<List<Label>> getAll(){
        return labelListData;
    }

    public void getAllLabels(int userId, Token token) {
        api.getAllLabels(userId, token);
    }

    public void getLabelById(int labelId, MutableLiveData<Label> labelData, Token token) {
        api.getLabelById(labelId, labelData, token);
    }

    public void createLabel(Label label, int userId, Token token) {
        api.createLabel(label, userId, token);
    }

    public void updateLabel(int labelId, Label label, int userId, Token token) {
        api.updateLabel(labelId, label, userId, token);
    }

    public void deleteLabel(int labelId, int userId, Token token) {
        api.deleteLabel(labelId, userId, token);
    }
}