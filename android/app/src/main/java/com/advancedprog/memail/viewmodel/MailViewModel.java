package com.advancedprog.memail.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;

import com.advancedprog.memail.model.entity.EnhancedMail;
import com.advancedprog.memail.model.entity.Mail;
import com.advancedprog.memail.model.entity.Token;
import com.advancedprog.memail.repository.MailRepository;

import java.util.List;

public class MailViewModel extends ViewModel {
    MailRepository mailRepository;
    LiveData<List<Mail>> mailData;
    LiveData<EnhancedMail> enhancedMailData;
    LiveData<List<EnhancedMail>> enhMails;

    public MailViewModel() {
        mailRepository = new MailRepository();
        mailData = mailRepository.getAll();
        enhancedMailData = mailRepository.getEnhanced();
        enhMails = mailRepository.getAllEnhanced();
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
        mailRepository.sendMail(token, mail);
    }

    public void getAllMails(Token token, Mail queryMail) {
        mailRepository.getAllMails(token, queryMail);
    }

    public void getAdvancedMails(Token token, Mail queryMail, String includes, String excludes) {
        mailRepository.getAdvancedMails(token, queryMail, includes, excludes);
    }

    public void getMailsForLabel(Token token, String labelId) {
        Mail queryMail = new Mail();
        queryMail.setLabel(labelId);
        mailRepository.getMailsForLabel(token, queryMail);
    }


    public void getMailById(Token token, String  id) {
        mailRepository.getMailById(token, id);
    }

    public void updateMail(Token token, Mail mail) {
        mailRepository.updateMail(token, mail);
    }

    public void deleteMail(Token token, String id) {
        mailRepository.deleteMail(token, id);
    }

    public void searchMails(Token token, String query, String labelId) {
        mailRepository.searchMails(token, query, labelId);
    }

    public void setReadStatus(Token token, Mail mail) {
        mailRepository.setReadStatus(token, mail);
    }

    public void markAsSpam(Token token, String id) {
        mailRepository.markAsSpam(token, id);
    }

    public void unmarkAsSpam(Token token, String id) {
        mailRepository.unmarkAsSpam(token, id);
    }

    public void markAsFavorite(Token token, String id) {
        mailRepository.markAsFavorite(token, id);
    }

    public void unmarkAsFavorite(Token token, String id) {
        mailRepository.unmarkAsFavorite(token, id);
    }

    public void getMailsByFolder(Token token, String folder) {
        mailRepository.getMailsByFolder(token, folder);
    }

    public void getFavoriteMails(Token token) {
        mailRepository.getFavoriteMails(token);
    }

    public void findEnhancedList(List<Token> tokens, List<String> ids) {
        mailRepository.findEnhancedList(tokens, ids);
    }
}
