package com.advancedprog.memail.model.api;

import android.util.Log;

import androidx.annotation.NonNull;
import androidx.lifecycle.MutableLiveData;

import com.advancedprog.memail.model.helpers.MeMailApplication;
import com.advancedprog.memail.model.dao.MailDao;
import com.advancedprog.memail.model.entity.EnhancedMail;
import com.advancedprog.memail.model.entity.Mail;
import com.advancedprog.memail.model.entity.Token;
import com.advancedprog.memail.model.route.MailRoute;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MailAPI {
    private final MutableLiveData<List<Mail>> mailData;
    private final MutableLiveData<EnhancedMail> enhancedMailData;
    private final MutableLiveData<List<EnhancedMail>> enhMails;
    private final MailDao mailDao;
    private final MailRoute webServiceAPI;
    private final Executor executor;

    public MailAPI(MutableLiveData<List<Mail>> mailData,
                   MutableLiveData<EnhancedMail> enhancedMailData,
                   MutableLiveData<List<EnhancedMail>> enhMails, MailDao mailDao) {
        this.mailData = mailData;
        this.enhancedMailData = enhancedMailData;
        this.enhMails = enhMails;
        this.mailDao = mailDao;
        this.webServiceAPI = MeMailApplication.getRetrofit().create(MailRoute.class);
        this.executor = MeMailApplication.getExecutor();
    }

    //sends a mail to another user
    public void sendMail(Token token, Mail mail) {
        //server request
        Map<String, Object> mailFields  = new HashMap<>();
        mailFields.put("receiver", mail.getReceiver());
        mailFields.put("title", mail.getTitle());
        mailFields.put("content", mail.getContent());

        //mailRoute.sendMail("Bearer " + token.getAccessToken(), mailData);


        Call<Mail> call = webServiceAPI.sendMail(token.authHeader(), mailFields );
        call.enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<Mail> call, @NonNull Response<Mail> response) {
                //action failed scenario
                if (!response.isSuccessful()) {
                    Log.e("Mail", "Error: can't send mail. " + response.message());
                    return;
                }
                executor.execute(() -> {
                    //mail sent successfully scenario
                    if (response.body() != null) {
                        Mail mail = response.body();
                        List<Mail> mailList = mailData.getValue() != null ?
                                mailData.getValue() : new ArrayList<>();
                        mailList.add(mail);
                        mailDao.insert(mail);
                        mailData.postValue(mailList);
                    }
                });
            }

            @Override
            public void onFailure(@NonNull Call<Mail> call, @NonNull Throwable t) {
                if(t.getMessage() != null) {
                    Log.e("Mail", "Mail cannot be sent, Error: " + t.getMessage());
                }
            }
        });
    }

    //gets all the mails which belong to the user
    public void getAllMails(Token token, Mail queryMail) {
        //server request
        Call<List<Mail>> call = webServiceAPI.getAllMails(
                token.authHeader(),
                queryMail.getFolder(),
                queryMail.getIsSpam(),
                queryMail.getIsFavorite(),
                queryMail.getSender(),
                queryMail.getLabel()
        );
        call.enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<List<Mail>> call,
                                   @NonNull Response<List<Mail>> response) {
                //action failed scenario
                if (!response.isSuccessful()) {
                    Log.e("Mail", "Error: can't get all mails. " + response.message());
                    return;
                }
                executor.execute(() -> {
                    List<Mail> mails = response.body() != null ? response.body() : new ArrayList<>();
                    mailDao.clear();
                    mailDao.insert(mails);
                    mailData.postValue(mails);
                });
            }

            @Override
            public void onFailure(@NonNull Call<List<Mail>> call, @NonNull Throwable t) {
                Log.e("Mail", "Error: can't get all mails. " + t.getMessage());
            }
        });
    }

    public void getAdvancedMails(Token token, Mail queryMail, String includes, String excludes) {
        Call<List<Mail>> call = webServiceAPI.getAdvancedMails(
                token.authHeader(),
                queryMail.getFolder(),
                queryMail.getIsSpam(),
                queryMail.getIsFavorite(),
                queryMail.getSender(),
                queryMail.getReceiver(),
                queryMail.getTitle(),
                includes,
                excludes
        );
        call.enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<List<Mail>> call,
                                   @NonNull Response<List<Mail>> response) {
                //action failed scenario
                if (!response.isSuccessful()) {
                    Log.e("Mail", "Error: can't get advanced mails. " + response.message());
                    return;
                }
                executor.execute(() -> mailData.postValue(response.body()));
            }

            @Override
            public void onFailure(@NonNull Call<List<Mail>> call, @NonNull Throwable t) {
                System.out.println(t.getMessage());
            }
        });
    }

    public void getMailsForLabel(Token token, Mail queryMail) {
        Call<List<Mail>> call = webServiceAPI.getMailsForLabel(
                token.authHeader(),
                queryMail.getLabel(),
                queryMail.getFolder(),
                queryMail.getIsSpam(),
                queryMail.getIsFavorite(),
                queryMail.getSender(),
                queryMail.getReceiver()
        );
        call.enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<List<Mail>> call,
                                   @NonNull Response<List<Mail>> response) {
                //action failed scenario
                if (!response.isSuccessful()) {
                    System.out.println(response.message());
                    return;
                }
                executor.execute(() -> mailData.postValue(response.body()));
            }

            @Override
            public void onFailure(@NonNull Call<List<Mail>> call, @NonNull Throwable t) {
                Log.e("Mail", "Error: can't get mails for label. " + t.getMessage());
            }
        });
    }

    public void getMailById(Token token, String id) {
        Call<EnhancedMail> call = webServiceAPI.getMailById(token.authHeader(), id);
        call.enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<EnhancedMail> call,
                                   @NonNull Response<EnhancedMail> response) {
                //action failed scenario
                if (!response.isSuccessful()) {
                    System.out.println(response.message());
                    return;
                }
                executor.execute(() -> {
                    List<EnhancedMail> updatedList = enhMails.getValue();
                    if(updatedList == null) {
                        return;
                    }
                    updatedList.add(response.body());
                    enhancedMailData.postValue(response.body());
                    enhMails.postValue(updatedList);
                });
            }

            @Override
            public void onFailure(@NonNull Call<EnhancedMail> call, @NonNull Throwable t) {
                Log.e("Mail", "Error: can't get mail by id. " + t.getMessage());
            }
        });
    }

    public void updateMail(Token token, Mail mail) {
        Call<Void> call = webServiceAPI.updateMail(token.authHeader(), mail.getId(), mail);
        call.enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<Void> call, @NonNull Response<Void> response) {
                //action failed scenario
                if (!response.isSuccessful()) {
                    System.out.println(response.message());
                    return;
                }
                executor.execute(() -> mailDao.updateMailById(mail.getId(), mail.getTitle(), mail.getContent()));
            }

            @Override
            public void onFailure(@NonNull Call<Void> call, @NonNull Throwable t) {
                System.out.println(t.getMessage());
            }
        });
    }

    public void deleteMail(Token token, String id) {
        Call<Void> call = webServiceAPI.deleteMail(token.authHeader(), id);
        call.enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<Void> call, @NonNull Response<Void> response) {
                //action failed scenario
                if (!response.isSuccessful()) {
                    System.out.println(response.message());
                    return;
                }
                executor.execute(() -> {
                    Mail deleted = mailDao.getMailByID(id);
                    List<Mail> updated = mailData.getValue() != null ? mailData.getValue() : new ArrayList<>();
                    updated.remove(deleted);
                    mailDao.deleteById(id);
                    mailData.postValue(updated);
                });
            }

            @Override
            public void onFailure(@NonNull Call<Void> call, @NonNull Throwable t) {
                Log.e("Mail", "Error: can't delete mail. " + t.getMessage());
            }
        });
    }

    public void searchMails(Token token, String query, String labelId) {
        Call<List<Mail>> call = webServiceAPI.searchMails(token.authHeader(), query, labelId);
        call.enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<List<Mail>> call,
                                   @NonNull Response<List<Mail>> response) {
                //action failed scenario
                if (!response.isSuccessful()) {
                    System.out.println(response.message());
                    return;
                }
                executor.execute(() -> mailData.postValue(response.body()));
            }

            @Override
            public void onFailure(@NonNull Call<List<Mail>> call, @NonNull Throwable t) {
                Log.e("Mail", "Error: couldn't search mails. " + t.getMessage());
            }
        });
    }

    public void setReadStatus(Token token, Mail mail) {
        Call<Mail> call = webServiceAPI.setReadStatus(token.authHeader(), mail.getId(), mail);
        call.enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<Mail> call, @NonNull Response<Mail> response) {
                //action failed scenario
                if (!response.isSuccessful()) {
                    Log.e("Mail", "Error: couldn't set read status. " + response.message());
                    return;
                }
                executor.execute(() -> {
                    if (response.body() != null) {
                        //updates the mail's read status in our mailData
                        mail.setIsRead(response.body().getIsRead());
                        mailDao.update(mail);
                    }
                });
            }

            @Override
            public void onFailure(@NonNull Call<Mail> call, @NonNull Throwable t) {
                Log.e("Mail", "Error: couldn't set read status. " + t.getMessage());
            }
        });
    }

    public void markAsSpam(Token token, String id) {
        Call<Void> call = webServiceAPI.markAsSpam(token.authHeader(), id);
        call.enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<Void> call, @NonNull Response<Void> response) {
                //action failed scenario
                if (!response.isSuccessful()) {
                    Log.e("Mail", "Error: can't mark mail as spam. " + response.message());
                    return;
                }
                executor.execute(() -> {
                    List<Mail> mails = mailData.getValue() != null ? mailData.getValue() : new ArrayList<>();
                    for (Mail mail : mails) {
                        if (mail.getId().equals(id)) {
                            mail.setIsSpam(true);
                            mailDao.update(mail);
                        }
                    }
                    mailData.postValue(new ArrayList<>(mails));
                });
            }

            @Override
            public void onFailure(@NonNull Call<Void> call, @NonNull Throwable t) {
                Log.e("Mail", "Error: couldn't mark as spam. " + t.getMessage());
            }
        });
    }

    public void unmarkAsSpam(Token token, String id) {
        Call<Void> call = webServiceAPI.unmarkAsSpam(token.authHeader(), id);
        call.enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<Void> call, @NonNull Response<Void> response) {
                //action failed scenario
                if (!response.isSuccessful()) {
                    Log.e("Mail", "Error: can't unmark mail as spam. " + response.message());
                    return;
                }
                executor.execute(() -> {
                    List<Mail> mails = mailData.getValue() != null ? mailData.getValue() : new ArrayList<>();
                    for (Mail mail : mails) {
                        if (mail.getId().equals(id)) {
                            mail.setIsSpam(false);
                            mailDao.update(mail);
                        }
                    }
                    mailData.postValue(new ArrayList<>(mails));
                });
            }

            @Override
            public void onFailure(@NonNull Call<Void> call, @NonNull Throwable t) {
                Log.e("Mail", "Error: couldn't unmark as spam. " + t.getMessage());
            }
        });
    }

    public void markAsFavorite(Token token, String id) {
        Call<Void> call = webServiceAPI.markAsFavorite(token.authHeader(), id);
        call.enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<Void> call, @NonNull Response<Void> response) {
                //action failed scenario
                if (!response.isSuccessful()) {
                    Log.e("Mail", "Error: can't mark mail as favorite. " + response.message());
                    return;
                }
                executor.execute(() -> {
                    List<Mail> mails = mailData.getValue() != null ? mailData.getValue() : new ArrayList<>();
                    for (Mail mail : mails) {
                        if (mail.getId().equals(id)) {
                            mail.setIsFavorite(true);
                            mailDao.update(mail);
                        }
                    }
                    mailData.postValue(new ArrayList<>(mails));
                });
            }

            @Override
            public void onFailure(@NonNull Call<Void> call, @NonNull Throwable t) {
                Log.e("Mail", "Error: couldn't mark as favorite. " + t.getMessage());
            }
        });
    }

    public void unmarkAsFavorite(Token token, String id) {
        Call<Void> call = webServiceAPI.unmarkAsFavorite(token.authHeader(), id);
        call.enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<Void> call, @NonNull Response<Void> response) {
                //action failed scenario
                if (!response.isSuccessful()) {
                    Log.e("Mail", "Error: can't unmark mail as favorite. " + response.message());
                    return;
                }
                executor.execute(() -> {
                    List<Mail> mails = mailData.getValue() != null ? mailData.getValue() : new ArrayList<>();
                    for (Mail mail : mails) {
                        if (mail.getId().equals(id)) {
                            mail.setIsFavorite(false);
                            mailDao.update(mail);
                        }
                    }
                    mailData.postValue(new ArrayList<>(mails));
                });
            }

            @Override
            public void onFailure(@NonNull Call<Void> call, @NonNull Throwable t) {
                Log.e("Mail", "Error: couldn't unmark as favorite. " + t.getMessage());
            }
        });
    }

    public void getMailsByLabel(Token token, String labelId) {
        Mail queryMail = new Mail();
        queryMail.setLabel(labelId);
        getMailsForLabel(token, queryMail);
    }
    public void getMailsByFolder(Token token, String folder) {
        Call<List<Mail>> call = webServiceAPI.getAllMails(
                token.authHeader(),
                folder,
                null,  // isSpam
                null,  // isFavorite
                null,  // sender
                null   // label
        );
        call.enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<List<Mail>> call, @NonNull Response<List<Mail>> response) {
                if (!response.isSuccessful()) {
                    Log.e("MailAPI", "Failed to get mails by folder: " + response.message());
                    return;
                }
                executor.execute(() -> {
                    List<Mail> mails = response.body() != null ? response.body() : new ArrayList<>();
                    mailDao.clear();
                    mailDao.insert(mails);
                    mailData.postValue(mails);
                });
            }

            @Override
            public void onFailure(@NonNull Call<List<Mail>> call, @NonNull Throwable t) {
                Log.e("MailAPI", "Failed to get mails by folder: " + t.getMessage());
            }
        });
    }

    public void getFavoriteMails(Token token) {
        Call<List<Mail>> call = webServiceAPI.getAllMails(
                token.authHeader(),
                null,       // folder
                null,       // isSpam
                true,       // isFavorite
                null,       // sender
                null        // label
        );
        call.enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<List<Mail>> call, @NonNull Response<List<Mail>> response) {
                if (!response.isSuccessful()) {
                    Log.e("MailAPI", "Failed to get favorite mails: " + response.message());
                    return;
                }
                executor.execute(() -> {
                    List<Mail> mails = response.body() != null ? response.body() : new ArrayList<>();
                    mailDao.clear();
                    mailDao.insert(mails);
                    mailData.postValue(mails);
                });
            }

            @Override
            public void onFailure(@NonNull Call<List<Mail>> call, @NonNull Throwable t) {
                Log.e("MailAPI", "Failed to get favorite mails: " + t.getMessage());
            }
        });
    }

}
