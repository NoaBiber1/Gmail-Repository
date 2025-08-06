package com.advancedprog.memail.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.advancedprog.memail.model.entity.Label;
import com.advancedprog.memail.model.entity.Token;
import com.advancedprog.memail.repository.LabelRepository;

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

    public void getLabelById(String labelId, MutableLiveData<Label> labelData, Token token) {
        repository.getLabelById(labelId, labelData, token);
    }

    public void createLabel(Label label, String userId, Token token) {
        repository.createLabel(label, userId, token);
    }

    public void updateLabel(String labelId, Label label, String userId, Token token) {
        repository.updateLabel(labelId, label, userId, token);
    }

    public void deleteLabel(String labelId, String userId, Token token) {
        repository.deleteLabel(labelId, userId, token);
    }

    public void refreshFromServer(String userId, Token token) {
        repository.getAllLabels(userId, token);
    }
}