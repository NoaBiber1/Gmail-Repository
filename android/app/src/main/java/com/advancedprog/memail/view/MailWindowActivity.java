package com.advancedprog.memail.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.PopupMenu;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.advancedprog.memail.R;
import com.advancedprog.memail.model.entity.EnhancedMail;
import com.advancedprog.memail.model.entity.Label;
import com.advancedprog.memail.model.entity.Token;
import com.advancedprog.memail.viewmodel.LabelViewModel;
import com.advancedprog.memail.viewmodel.MailViewModel;

import java.util.List;

public class MailWindowActivity extends AppCompatActivity {
    private final MailViewModel mvm = new MailViewModel();
    private final LabelViewModel lvm = new LabelViewModel();
    private Token token;
    private int id;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mail_window);

        token = (Token) getIntent().getSerializableExtra("token");
        id = getIntent().getIntExtra("id", -1);
        mvm.getMailById(token, id);
        TextView subject = findViewById(R.id.subject);
        TextView sender = findViewById(R.id.sender);
        TextView date = findViewById(R.id.date);
        TextView body = findViewById(R.id.body);

        mvm.getEnhanced().observe(this, mail -> {
            lvm.getAllLabels(mail.getReceiver(), token);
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
        ImageButton label = findViewById(R.id.btn_label);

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
        markUnread.setOnClickListener(v -> mvm.setReadStatus(token, mvm.getEnhanced().getValue()));
        //marks/unmarks the mail as spam
        markAsSpam(spam);
        //shows label menu and lets you add a label to the mail
        label.setOnClickListener(v -> {
            List<Label> labels = lvm.getLabels().getValue();
            if (labels == null) {
                return;
            }
            PopupMenu menu = new PopupMenu(this, v);
            //adds all labels to the popup menu
            for (int i = 0; i < labels.size(); i++) {
                menu.getMenu().add(Menu.NONE, i, i, labels.get(i).getName());
            }

            menu.setOnMenuItemClickListener(item -> {
                EnhancedMail mail = mvm.getEnhanced().getValue();
                if(mail == null ) {
                    return false;
                }
                Label chosenLabel = labels.get(item.getItemId());
                lvm.updateLabel(chosenLabel.getId(), chosenLabel, mail.getReceiver(), token);
                return true;
            });
        });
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