package com.advancedprog.memail.view.activities.mail;

import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.advancedprog.memail.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import androidx.lifecycle.ViewModelProvider;
import com.advancedprog.memail.viewmodel.MailViewModel;
import com.advancedprog.memail.model.entity.Token;
import com.advancedprog.memail.model.entity.Mail;

import java.util.Objects;

public class ComposeMailActivity extends AppCompatActivity {

    private TextInputEditText editTextTo, editTextSubject, editTextBody;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_compose_mail);

        Token jwtToken = (Token) getIntent().getSerializableExtra("token");
        String userId = getIntent().getStringExtra("userId");
        long expiresAt = System.currentTimeMillis() + 3600000;
        Token token = new Token(jwtToken, expiresAt);

        // forward/reply scenario
        String receiver = getIntent().getStringExtra("receiver");
        String title = getIntent().getStringExtra("title");
        String content = getIntent().getStringExtra("content");

        MailViewModel mailViewModel = new ViewModelProvider(this).get(MailViewModel.class);

        MaterialButton sendButton = findViewById(R.id.sendButton);
        ImageButton btnClose = findViewById(R.id.btnClose);
        editTextTo = findViewById(R.id.editTextTo);
        editTextSubject = findViewById(R.id.editTextSubject);
        editTextBody = findViewById(R.id.editTextBody);



        if (receiver != null) {
            editTextTo.setText(receiver);
        }
        if (title != null) {
            editTextSubject.setText(title);
        }
        if (content != null) {
            editTextBody.setText(content);
        }

        btnClose.setOnClickListener(v -> finish());

        sendButton.setOnClickListener(v -> {
            String to = Objects.requireNonNull(editTextTo.getText()).toString().trim();
            String subject = Objects.requireNonNull(editTextSubject.getText()).toString().trim();
            String body = Objects.requireNonNull(editTextBody.getText()).toString().trim();

            if (to.isEmpty()) {
                editTextTo.setError("Recipient required");
                return;
            }

            Mail mail = new Mail(to, subject, body);
            mailViewModel.sendMail(token, mail);
            Toast.makeText(this, "Mail sent to: " + to, Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}