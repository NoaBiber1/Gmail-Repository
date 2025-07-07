package com.advancedprog.memail.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;

import com.advancedprog.memail.model.entity.Label;
import com.advancedprog.memail.model.entity.Token;
import com.advancedprog.memail.model.entity.User;
import com.advancedprog.memail.repository.TokenRepository;

import java.util.List;

public class TokenViewModel extends ViewModel {

    private TokenRepository repository;
    private LiveData<Token> tokens;

    public TokenViewModel(){
        this.repository = new TokenRepository();
        this.tokens = repository.getAll();
    }

    public LiveData<Token> getTokens() {
        return tokens;
    }

    public void login(User user) {
        repository.login(user);
    }

    public void logout(String accessTokenBearer) {
        repository.logout(accessTokenBearer);
    }
}