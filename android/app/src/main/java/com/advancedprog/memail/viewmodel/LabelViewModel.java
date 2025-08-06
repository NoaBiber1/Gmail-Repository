package com.advancedprog.memail.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.advancedprog.memail.model.entity.Label;
import com.advancedprog.memail.model.entity.Token;
import com.advancedprog.memail.repository.LabelRepository;
import com.advancedprog.memail.model.api.LabelAPI;

import java.util.List;

public class LabelViewModel extends ViewModel {
    private final LabelRepository repository;

    public LabelViewModel() {
        this.repository = new LabelRepository();
    }

    public LiveData<List<Label>> getLabels(String userId) {
        return repository.getAll(userId);
    }

    public void getAllLabels(String userId, Token token) {
        repository.getAllLabels(userId, token);
    }

    public void getLabelById(int labelId, MutableLiveData<Label> labelData, Token token) {
        repository.getLabelById(labelId, labelData, token);
    }

    public void createLabel(Label label, String userId, Token token, LabelAPI.LabelCreateCallback callback) {
        repository.createLabel(label, userId, token, callback);
    }

    public void updateLabel(int labelId, Label label, String userId, Token token) {
        repository.updateLabel(labelId, label, userId, token);
    }

    public void deleteLabel(int labelId, int userId, Token token) {
        repository.deleteLabel(labelId, userId, token);
    }

    public void refreshFromServer(String userId, Token token) {
        repository.getAllLabels(userId, token);
    }
}