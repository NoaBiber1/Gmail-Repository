package com.advancedprog.memail.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.advancedprog.memail.model.entity.Label;
import com.advancedprog.memail.model.entity.Token;
import com.advancedprog.memail.repository.LabelRepository;

import java.util.List;

public class LabelViewModel extends ViewModel {

    private LabelRepository repository;
    private LiveData<List<Label>> labels;

    public LabelViewModel(){
        this.repository = new LabelRepository();
        this.labels = repository.getAll();
    }

    public LiveData<List<Label>> getLabels() {
        return labels;
    }

    public void getAllLabels(int userId, Token token) {
        repository.getAllLabels(userId, token);
    }

    public void getLabelById(int labelId, MutableLiveData<Label> labelData, Token token) {
        repository.getLabelById(labelId, labelData, token);
    }

    public void createLabel(Label label, int userId, Token token) {
        repository.createLabel(label, userId, token);
    }

    public void updateLabel(int labelId, Label label, int userId, Token token) {
        repository.updateLabel(labelId, label, userId, token);
    }

    public void deleteLabel(int labelId, int userId, Token token) {
        repository.deleteLabel(labelId, userId, token);
    }
}