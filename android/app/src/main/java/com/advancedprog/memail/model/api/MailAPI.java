package com.advancedprog.memail.model.api;

import androidx.annotation.NonNull;
import androidx.lifecycle.MutableLiveData;

import com.advancedprog.memail.MeMailApplication;
import com.advancedprog.memail.model.dao.MailDao;
import com.advancedprog.memail.model.entity.EnhancedMail;
import com.advancedprog.memail.model.entity.Mail;
import com.advancedprog.memail.model.entity.Token;
import com.advancedprog.memail.model.route.MailRoute;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MailAPI {
    private final MutableLiveData<List<Mail>> mailData;
    private final MutableLiveData<EnhancedMail> enhancedMailData;
    private final MailDao mailDao;
    private final MailRoute webServiceAPI;

    public MailAPI(MutableLiveData<List<Mail>> mailData,
                   MutableLiveData<EnhancedMail> enhancedMailData, MailDao mailDao) {
        this.mailData = mailData;
        this.enhancedMailData = enhancedMailData;
        this.mailDao = mailDao;
        this.webServiceAPI = MeMailApplication.getRetrofit().create(MailRoute.class);
    }

    //sends a mail to another user
    public void sendMail(Token token, Mail mail) {
        //server request
        Call<Mail> call = webServiceAPI.sendMail(token.authHeader(), mail);
        call.enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<Mail> call, @NonNull Response<Mail> response) {
                //action failed scenario
                if (!response.isSuccessful()) {
                    System.out.println(response.message());
                    return;
                }
                new Thread(() -> {
                    //mail sent successfully scenario
                    if (response.body() != null) {
                        Mail mail = response.body();
                        List<Mail> mailList = mailData.getValue() != null ?
                                mailData.getValue() : new ArrayList<>();
                        mailList.add(mail);
                        mailDao.insert(mail);
                        mailData.postValue(mailList);
                    }
                }).start();
            }

            @Override
            public void onFailure(@NonNull Call<Mail> call, @NonNull Throwable t) {
                System.out.println(t.getMessage());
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
                    System.out.println(response.message());
                    return;
                }
                new Thread(() -> {
                    List<Mail> mails = response.body() != null ? response.body() : new ArrayList<>();
                    mailDao.clear();
                    mailDao.insert(mails);
                    mailData.postValue(mails);
                }).start();
            }

            @Override
            public void onFailure(@NonNull Call<List<Mail>> call, @NonNull Throwable t) {
                System.out.println(t.getMessage());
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
                    System.out.println(response.message());
                    return;
                }
                new Thread(() -> {
                    List<Mail> result = response.body() != null ? response.body() : new ArrayList<>();
                    mailDao.clear();
                    mailDao.insert(result);
                    mailData.postValue(result);
                }).start();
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
                new Thread(() -> {
                    List<Mail> result = response.body() != null ? response.body() : new ArrayList<>();
                    mailDao.clear();
                    mailDao.insert(result);
                    mailData.postValue(result);
                }).start();
            }

            @Override
            public void onFailure(@NonNull Call<List<Mail>> call, @NonNull Throwable t) {
                System.out.println(t.getMessage());
            }
        });
    }

    public void getMailById(Token token, int id) {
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
                new Thread(() -> enhancedMailData.postValue(response.body())).start();
            }

            @Override
            public void onFailure(@NonNull Call<EnhancedMail> call, @NonNull Throwable t) {
                System.out.println(t.getMessage());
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
                new Thread(() -> mailDao.update(mail)).start();
            }

            @Override
            public void onFailure(@NonNull Call<Void> call, @NonNull Throwable t) {
                System.out.println(t.getMessage());
            }
        });
    }

    public void deleteMail(Token token, int id) {
        Call<Void> call = webServiceAPI.deleteMail(token.authHeader(), id);
        call.enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<Void> call, @NonNull Response<Void> response) {
                //action failed scenario
                if (!response.isSuccessful()) {
                    System.out.println(response.message());
                    return;
                }
                new Thread(() -> mailDao.deleteById(id)).start();
            }

            @Override
            public void onFailure(@NonNull Call<Void> call, @NonNull Throwable t) {
                System.out.println(t.getMessage());
            }
        });
    }

    public void searchMails(Token token, String query, Integer labelId) {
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
                new Thread(() -> {
                    List<Mail> result = response.body();
                    mailDao.clear();
                    mailDao.insert(result);
                    mailData.postValue(result);
                }).start();
            }

            @Override
            public void onFailure(@NonNull Call<List<Mail>> call, @NonNull Throwable t) {
                System.out.println(t.getMessage());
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
                    System.out.println(response.message());
                    return;
                }
                new Thread(() -> {
                    if (response.body() != null) {
                        //updates the mail's read status in our mailData
                        mail.setIsRead(response.body().getIsRead());
                        mailDao.update(mail);
                    }
                }).start();
            }

            @Override
            public void onFailure(@NonNull Call<Mail> call, @NonNull Throwable t) {
                System.out.println(t.getMessage());
            }
        });
    }

    public void markAsSpam(Token token, int id) {
        Call<Void> call = webServiceAPI.markAsSpam(token.authHeader(), id);
        call.enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<Void> call, @NonNull Response<Void> response) {
                //action failed scenario
                if (!response.isSuccessful()) {
                    System.out.println(response.message());
                    return;
                }
                new Thread(() -> {
                    List<Mail> mails = mailData.getValue() != null ? mailData.getValue() : new ArrayList<>();
                    for(Mail mail : mails) {
                        if (mail.getId() == id) {
                            mail.setIsSpam(true);
                            mailDao.update(mail);
                        }
                    }
                    mailData.postValue(new ArrayList<>(mails));
                }).start();
            }

            @Override
            public void onFailure(@NonNull Call<Void> call, @NonNull Throwable t) {
                System.out.println(t.getMessage());
            }
        });
    }

    public void unmarkAsSpam(Token token, int id) {
        Call<Void> call = webServiceAPI.unmarkAsSpam(token.authHeader(), id);
        call.enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<Void> call, @NonNull Response<Void> response) {
                //action failed scenario
                if (!response.isSuccessful()) {
                    System.out.println(response.message());
                    return;
                }
                new Thread(() -> {
                    List<Mail> mails = mailData.getValue() != null ? mailData.getValue() : new ArrayList<>();
                    for(Mail mail : mails) {
                        if (mail.getId() == id) {
                            mail.setIsSpam(false);
                            mailDao.update(mail);
                        }
                    }
                    mailData.postValue(new ArrayList<>(mails));
                }).start();
            }

            @Override
            public void onFailure(@NonNull Call<Void> call, @NonNull Throwable t) {
                System.out.println(t.getMessage());
            }
        });
    }

    public void markAsFavorite(Token token, int id) {
        Call<Void> call = webServiceAPI.markAsFavorite(token.authHeader(), id);
        call.enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<Void> call, @NonNull Response<Void> response) {
                //action failed scenario
                if (!response.isSuccessful()) {
                    System.out.println(response.message());
                    return;
                }
                new Thread(() -> {
                    List<Mail> mails = mailData.getValue() != null ? mailData.getValue() : new ArrayList<>();
                    for(Mail mail : mails) {
                        if (mail.getId() == id) {
                            mail.setIsFavorite(true);
                            mailDao.update(mail);
                        }
                    }
                    mailData.postValue(new ArrayList<>(mails));
                }).start();
            }

            @Override
            public void onFailure(@NonNull Call<Void> call, @NonNull Throwable t) {
                System.out.println(t.getMessage());
            }
        });
    }

    public void unmarkAsFavorite(Token token, int id) {
        Call<Void> call = webServiceAPI.unmarkAsFavorite(token.authHeader(), id);
        call.enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<Void> call, @NonNull Response<Void> response) {
                //action failed scenario
                if (!response.isSuccessful()) {
                    System.out.println(response.message());
                    return;
                }
                new Thread(() -> {
                    List<Mail> mails = mailData.getValue() != null ? mailData.getValue() : new ArrayList<>();
                    for(Mail mail : mails) {
                        if (mail.getId() == id) {
                            mail.setIsFavorite(false);
                            mailDao.update(mail);
                        }
                    }
                    mailData.postValue(new ArrayList<>(mails));
                }).start();
            }

            @Override
            public void onFailure(@NonNull Call<Void> call, @NonNull Throwable t) {
                System.out.println(t.getMessage());
            }
        });
    }
}
