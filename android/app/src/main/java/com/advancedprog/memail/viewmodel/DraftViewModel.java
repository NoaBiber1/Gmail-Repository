package com.advancedprog.memail.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.advancedprog.memail.model.entity.Draft;
import com.advancedprog.memail.model.entity.Token;
import com.advancedprog.memail.repository.DraftRepository;

import java.util.List;

public class DraftViewModel extends ViewModel {
    DraftRepository draftRepository;
    LiveData<List<Draft>> draftData;

    public DraftViewModel() {
        this.draftRepository = new DraftRepository();
        this.draftData = draftRepository.getAll();
    }

    public LiveData<List<Draft>> getAll(){
        return draftData;
    }

    public void createDraft(Draft draft, Token token) {
        draftRepository.createDraft(draft, token);
    }

    public void updateDraft(int id, Draft draft, Token token) {
        draftRepository.updateDraft(id, draft, token);
    }

    public void getDraftById(int id, MutableLiveData<Draft> draftData, Token token) {
        draftRepository.getDraftById(id, draftData, token);
    }

    public void deleteDraft(int id, Token token) {
        draftRepository.deleteDraft(id, token);
    }

    public void getAllDrafts(Token token) {
        draftRepository.getAllDrafts(token);
    }
}
