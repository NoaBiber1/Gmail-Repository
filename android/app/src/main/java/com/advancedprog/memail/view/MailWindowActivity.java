package com.advancedprog.memail.view;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.advancedprog.memail.R;
import com.advancedprog.memail.model.entity.Token;
import com.advancedprog.memail.viewmodel.MailViewModel;

public class MailWindowActivity extends AppCompatActivity {
    private final MailViewModel mvm = new MailViewModel();
    private final Token token = (Token) getIntent().getSerializableExtra("token");
    private final int id = getIntent().getIntExtra("id", -1);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mail_window);

        mvm.getMailById(token, id);
        TextView subject = findViewById(R.id.subject);
        TextView sender = findViewById(R.id.sender);
        TextView date = findViewById(R.id.date);
        TextView body = findViewById(R.id.body);

        mvm.getEnhanced().observe(this, mail -> {
            subject.setText(mail.getTitle());
            sender.setText(mail.getSender());
            date.setText(mail.getTime().toString());
            body.setText(mail.getContent());
            setBtnsOnClick();
        });
    }

    private void setBtnsOnClick() {
        setTopBtnsOnClick();
        setBottomBtnsOnClick();
    }
    private void setBottomBtnsOnClick() {
        Button reply = findViewById(R.id.btn_reply);
        Button fwd = findViewById(R.id.btn_forward);
        String divider = "-----------------------------------\n";
        String fwdDivider = "---------Forwarded Message---------\n";

        reply.setOnClickListener(v -> {
            //TODO: uncomment and make sure it works after having the mail compose implementation
            /*Intent intent = new Intent(this, ComposeMailActivity.class);
            EnhancedMail mail = mvm.getEnhanced().getValue();
            if(mail == null) {
                return;
            }
            intent.putExtra("receiver", mail.getSenderEmail());
            intent.putExtra("title", "Re: " + mail.getTitle());
            intent.putExtra("content", divider + mail.getContent());
            startActivity(intent);*/
        });

        fwd.setOnClickListener(v -> {
            //TODO: uncomment and make sure it works after having the mail compose implementation
            /*Intent intent = new Intent(this, ComposeMailActivity.class);
            EnhancedMail mail = mvm.getEnhanced().getValue();
            if(mail == null) {
                return;
            }
            intent.putExtra("title", "Fwd: " + mail.getTitle());
            intent.putExtra("content", fwdDivider + mail.getContent());
            startActivity(intent);*/
        });
    }

    private void setTopBtnsOnClick() {
        ImageButton back = findViewById(R.id.btn_back);
        ImageButton favorite = findViewById(R.id.btn_favorite);
        ImageButton delete = findViewById(R.id.btn_delete);
        ImageButton markUnread = findViewById(R.id.btn_unread);
        ImageButton spam = findViewById(R.id.btn_spam);

        //if back is pressed we close the mail window
        back.setOnClickListener(v -> finish());
        //marks/unmarks as favorite when favorite button is clicked
        markAsFavorite(favorite);
        //deletes the mail and ends the activity
        delete.setOnClickListener(v -> {
            mvm.deleteMail(token, id);
            finish();
        });
        //marks the mail as read/unread
        mvm.getEnhanced().observe(this, v -> markUnread.setOnClickListener(l -> mvm.setReadStatus(token, v)));
        //marks/unmarks the mail as spam
        markAsSpam(spam);

    }

    private void markAsFavorite(ImageButton favoriteBtn) {
        mvm.getEnhanced().observe(this, mail -> {
            if(mail.getIsFavorite()) {
                favoriteBtn.setOnClickListener(v -> {
                    favoriteBtn.setImageResource(R.drawable.baseline_unfavorite_24);
                    mvm.unmarkAsFavorite(token, id);
                });
            } else {
                favoriteBtn.setOnClickListener(v -> {
                    favoriteBtn.setImageResource(R.drawable.baseline_favorite_24);
                    mvm.markAsFavorite(token, id);
                });
            }
        });
    }

    private void markAsSpam(ImageButton spamBtn) {
        mvm.getEnhanced().observe(this, mail -> {
            if (mail.getIsSpam()) {
                spamBtn.setOnClickListener(v -> mvm.unmarkAsSpam(token, id));
            } else {
                spamBtn.setOnClickListener(v -> mvm.markAsSpam(token, id));
            }
        });
    }
}