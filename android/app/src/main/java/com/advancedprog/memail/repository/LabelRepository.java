package com.advancedprog.memail.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.advancedprog.memail.model.AppDB;
import com.advancedprog.memail.model.api.LabelAPI;
import com.advancedprog.memail.model.dao.LabelDao;
import com.advancedprog.memail.model.entity.Label;
import com.advancedprog.memail.model.entity.Token;

import java.util.List;
import android.util.Log;

public class LabelRepository {
    private final LabelDao dao;
    private final LabelAPI api;

    public LabelRepository() {
        AppDB db = AppDB.getInstance();
        this.dao = db.labelDao();
        this.api = new LabelAPI(dao);
    }

    public LiveData<List<Label>> getAll(String userId){
        Log.d("LabelRepository", "getAll called with userId: " + userId);
        return dao.getAllLabels();
    }

    public void getAllLabels(String userId, Token token) {
        api.getAllLabels(userId, token);
    }

    public void getLabelById(String labelId, MutableLiveData<Label> labelData, Token token) {
        api.getLabelById(labelId, labelData, token);
    }

    public void createLabel(String name, Token token, LabelAPI.LabelCreateCallback callback) {
        api.createLabel(name, token, callback);
    }

    public void updateLabel(String labelId, Label label, String userId, Token token) {
        api.updateLabel(labelId, label, userId, token);
    }

    public void deleteLabel(String labelId, String userId, Token token) {
        api.deleteLabel(labelId, userId, token);
    }

    public void addLabelToMail(String mailId, String labelId, String token) {
        api.addLabelToMail(mailId, labelId, token);
    }
}