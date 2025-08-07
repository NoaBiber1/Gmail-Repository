package com.advancedprog.memail.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.advancedprog.memail.model.AppDB;
import com.advancedprog.memail.model.api.DraftAPI;
import com.advancedprog.memail.model.dao.DraftDao;
import com.advancedprog.memail.model.entity.Draft;
import com.advancedprog.memail.model.entity.Token;

import java.util.List;

public class DraftRepository {
    private final DraftDao dao;
    private final MutableLiveData<List<Draft>> draftListData;
    private final DraftAPI api;

    public DraftRepository(){
        AppDB db = AppDB.getInstance();
        this.dao = db.draftDao();
        this.draftListData = new MutableLiveData<>();
        this.api = new DraftAPI(draftListData, dao);
    }

    public LiveData<List<Draft>> getAll(){
        return draftListData;
    }

    public void createDraft(Draft draft, Token token) {
        api.createDraft(draft, token);
    }

    public void updateDraft(String id, Draft draft, Token token) {
        api.updateDraft(id, draft, token);
    }

    public void getDraftById(String id, MutableLiveData<Draft> draftData, Token token) {
        api.getDraftById(id, draftData, token);
    }

    public void deleteDraft(String id, Token token) {
        api.deleteDraft(id, token);
    }

    public void getAllDrafts(Token token) {
        api.getAllDrafts(token);
    }
}
