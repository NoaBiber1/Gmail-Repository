package com.advancedprog.memail.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.advancedprog.memail.model.AppDB;
import com.advancedprog.memail.model.api.MailAPI;
import com.advancedprog.memail.model.dao.MailDao;
import com.advancedprog.memail.model.entity.EnhancedMail;
import com.advancedprog.memail.model.entity.Mail;
import com.advancedprog.memail.model.entity.Token;

import java.util.ArrayList;
import java.util.List;

public class MailRepository {
    MailDao mailDao;
    MutableLiveData<List<Mail>> mailData;
    MutableLiveData<EnhancedMail> enhancedMailData;
    MutableLiveData<List<EnhancedMail>> enhMails;
    MailAPI mailApi;

    public MailRepository() {
        AppDB db = AppDB.getInstance();
        this.mailDao = db.mailDao();
        this.mailData = new MutableLiveData<>();
        this.enhancedMailData = new MutableLiveData<>();
        this.enhMails = new MutableLiveData<>();
        this.mailApi = new MailAPI(mailData, enhancedMailData, enhMails, mailDao);
    }

    public LiveData<List<Mail>> getAll() {
        return mailData;
    }

    public LiveData<EnhancedMail> getEnhanced() {
        return enhancedMailData;
    }

    public LiveData<List<EnhancedMail>> getAllEnhanced() {
        return this.enhMails;
    }
    public void sendMail(Token token, Mail mail) {
        mailApi.sendMail(token, mail);
    }

    public void getAllMails(Token token, Mail queryMail) {
        mailApi.getAllMails(token, queryMail);
    }

    public void getAdvancedMails(Token token, Mail queryMail, String includes, String excludes) {
        mailApi.getAdvancedMails(token, queryMail, includes, excludes);
    }

    public void getMailsForLabel(Token token, Mail queryMail) {
        mailApi.getMailsForLabel(token, queryMail);
    }

    public void getMailById(Token token, String id) {
        mailApi.getMailById(token, id);
    }

    public void updateMail(Token token, Mail mail) {
        mailApi.updateMail(token, mail);
    }

    public void deleteMail(Token token, String id) {
        mailApi.deleteMail(token, id);
    }

    public void searchMails(Token token, String query, String labelId) {
        mailApi.searchMails(token, query, labelId);
    }

    public void setReadStatus(Token token, Mail mail) {
        mailApi.setReadStatus(token, mail);
    }

    public void markAsSpam(Token token, String id) {
        mailApi.markAsSpam(token, id);
    }

    public void unmarkAsSpam(Token token, String id) {
        mailApi.unmarkAsSpam(token, id);
    }

    public void markAsFavorite(Token token, String id) {
        mailApi.markAsFavorite(token, id);
    }

    public void unmarkAsFavorite(Token token, String id) {
        mailApi.unmarkAsFavorite(token, id);
    }

    public void getMailsByLabel(Token token, String labelId) {
        mailApi.getMailsByLabel(token, labelId);
    }
    public void getMailsByFolder(Token token, String folder) {
        mailApi.getMailsByFolder(token, folder);
    }

    public void getFavoriteMails(Token token) {
        mailApi.getFavoriteMails(token);
    }

    public void findEnhancedList(List<Token> tokens, List<String> ids) {
        enhMails.postValue(new ArrayList<>());
        for(int i = 0; i < ids.size(); i++) {
            getMailById(tokens.get(i), ids.get(i));
        }
    }
}
