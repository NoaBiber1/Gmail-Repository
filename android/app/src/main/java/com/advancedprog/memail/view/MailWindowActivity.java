package com.advancedprog.memail.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.PopupMenu;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.advancedprog.memail.R;
import com.advancedprog.memail.model.entity.EnhancedMail;
import com.advancedprog.memail.model.entity.Label;
import com.advancedprog.memail.model.entity.Token;
import com.advancedprog.memail.viewmodel.LabelViewModel;
import com.advancedprog.memail.viewmodel.MailViewModel;

import java.util.List;

public class MailWindowActivity extends AppCompatActivity {
    private MailViewModel mvm;
    private LabelViewModel lvm;
    private Token token;
    private EnhancedMail mail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mail_window);

        token = (Token) getIntent().getSerializableExtra("token");
        mail = (EnhancedMail) getIntent().getSerializableExtra("mail");

        mvm = new ViewModelProvider(this).get(MailViewModel.class);
        lvm = new ViewModelProvider(this).get(LabelViewModel.class);

        // ודא שמביאים תוויות מהשרת
        if (mail != null) {
            lvm.refreshFromServer(mail.getReceiver(), token);
        }

        TextView subject = findViewById(R.id.subject);
        TextView sender = findViewById(R.id.sender);
        TextView date = findViewById(R.id.date);
        TextView body = findViewById(R.id.body);

        if (mail != null) {
            subject.setText(mail.getTitle());
            sender.setText(mail.getSenderName());
            date.setText(mail.getTime().toString());
            body.setText(mail.getContent());
        }

        setBtnsOnClick();
    }

    private void setBtnsOnClick() {
        setTopBtnsOnClick();
        setBottomBtnsOnClick();
    }

    private void setBottomBtnsOnClick() {
        Button reply = findViewById(R.id.btn_reply);
        Button fwd = findViewById(R.id.btn_forward);
        String divider = "-----------------------------------\n\n";
        String fwdDivider = "---------Forwarded Message---------\n\n";

        reply.setOnClickListener(v -> {
            Intent intent = new Intent(this, ComposeMailActivity.class);
            if (mail == null) return;
            intent.putExtras(getIntent());
            intent.putExtra("receiver", mail.getSenderEmail());
            intent.putExtra("title", "Re: " + mail.getTitle());
            intent.putExtra("content", divider + mail.getContent() + "\n\n" + divider);
            startActivity(intent);
        });

        fwd.setOnClickListener(v -> {
            Intent intent = new Intent(this, ComposeMailActivity.class);
            if (mail == null) return;
            intent.putExtras(getIntent());
            intent.putExtra("title", "Fwd: " + mail.getTitle());
            intent.putExtra("content", fwdDivider + mail.getContent() + "\n\n" + divider);
            startActivity(intent);
        });
    }

    private void setTopBtnsOnClick() {
        if (mail == null) return;

        ImageButton back = findViewById(R.id.btn_back);
        ImageButton favorite = findViewById(R.id.btn_favorite);
        ImageButton delete = findViewById(R.id.btn_delete);
        ImageButton markUnread = findViewById(R.id.btn_unread);
        ImageButton spam = findViewById(R.id.btn_spam);
        ImageButton label = findViewById(R.id.btn_label);

        back.setOnClickListener(v -> finish());

        favorite.setOnClickListener(v -> {
            if (mail.getIsFavorite()) {
                favorite.setImageResource(R.drawable.baseline_unfavorite_24);
                mvm.unmarkAsFavorite(token, mail.getId());
            } else {
                favorite.setImageResource(R.drawable.baseline_favorite_24);
                mvm.markAsFavorite(token, mail.getId());
            }
        });

        delete.setOnClickListener(v -> {
            mvm.deleteMail(token, mail.getId());
            finish();
        });

        markUnread.setOnClickListener(v -> mvm.setReadStatus(token, mail));

        spam.setOnClickListener(v -> {
            if (mail.getIsSpam()) {
                mvm.unmarkAsSpam(token, mail.getId());
            } else {
                mvm.markAsSpam(token, mail.getId());
            }
        });

        label.setOnClickListener(v -> {
            lvm.getLabels(mail.getReceiver()).observe(this, labels -> {
                if (labels == null || labels.isEmpty()) return;

                PopupMenu menu = new PopupMenu(this, v);

                for (int i = 0; i < labels.size(); i++) {
                    menu.getMenu().add(Menu.NONE, i, i, labels.get(i).getName());
                }

                menu.setOnMenuItemClickListener(item -> {
                    Label chosenLabel = labels.get(item.getItemId());
                    lvm.updateLabel(chosenLabel.getId(), chosenLabel, mail.getReceiver(), token);
                    return true;
                });

                menu.show();
            });
        });
    }
}
