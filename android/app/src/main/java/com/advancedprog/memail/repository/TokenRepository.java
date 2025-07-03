package com.advancedprog.memail.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.advancedprog.memail.model.AppDB;
import com.advancedprog.memail.model.api.LabelAPI;
import com.advancedprog.memail.model.api.TokenAPI;
import com.advancedprog.memail.model.dao.LabelDao;
import com.advancedprog.memail.model.dao.TokenDao;
import com.advancedprog.memail.model.entity.Label;
import com.advancedprog.memail.model.entity.Token;
import com.advancedprog.memail.model.entity.User;

import java.util.List;

public class TokenRepository {
    private TokenDao tokenDao;
    private MutableLiveData<Token> tokenData;
    private TokenAPI tokenApi;

    public TokenRepository(){
        AppDB db = AppDB.getInstance();
        this.tokenDao = db.tokenDao();
        this.tokenData = new MutableLiveData<>();
        this.tokenApi = new TokenAPI(tokenData, tokenDao);
    }

    public LiveData<Token> getAll(){
        return tokenData;
    }

    public void login(User user) {
        tokenApi.login(user);
    }

    public void logout(String accessTokenBearer) {
        tokenApi.logout(accessTokenBearer);
    }
}
