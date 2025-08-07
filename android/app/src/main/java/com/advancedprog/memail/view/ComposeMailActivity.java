package com.advancedprog.memail.view;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.widget.ImageButton;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.advancedprog.memail.R;
import com.advancedprog.memail.model.entity.Draft;
import com.advancedprog.memail.viewmodel.DraftViewModel;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import androidx.lifecycle.ViewModelProvider;
import com.advancedprog.memail.viewmodel.MailViewModel;
import com.advancedprog.memail.model.entity.Token;
import com.advancedprog.memail.model.entity.Mail;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class ComposeMailActivity extends AppCompatActivity {

    private static final int PICK_FILE_REQUEST_CODE = 1001;

    private TextInputEditText editTextTo, editTextSubject, editTextBody;
    private MaterialButton sendButton;
    private ImageButton btnAttach, btnClose;

    private List<Uri> attachedFiles = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_compose_mail);

        Token jwtToken = (Token) getIntent().getSerializableExtra("token");
        int userId = getIntent().getIntExtra("userId", -1);
        long expiresAt = System.currentTimeMillis() + 3600000;
        Token token = new Token(jwtToken, expiresAt);
        Log.d("TOKEN_DEBUG1", "Token: " + token);


        //forward/reply scenario
        String receiver = getIntent().getStringExtra("receiver");
        String title = getIntent().getStringExtra("title");
        String content = getIntent().getStringExtra("content");

        MailViewModel mailViewModel = new ViewModelProvider(this).get(MailViewModel.class);

        editTextTo = findViewById(R.id.editTextTo);
        editTextSubject = findViewById(R.id.editTextSubject);
        editTextBody = findViewById(R.id.editTextBody);
        sendButton = findViewById(R.id.sendButton);
        //btnAttach = findViewById(R.id.btnAttach);
        btnClose = findViewById(R.id.btnClose);

        if(receiver != null) {
            editTextTo.setText(receiver);
        }
        if(title != null) {
            editTextSubject.setText(title);
        }
        if(content != null) {
            editTextBody.setText(content);
        }

        btnClose.setOnClickListener(v -> {
                new androidx.appcompat.app.AlertDialog.Builder(this)
                        .setTitle("Discard Email?")
                        .setMessage("Are you sure you want to discard this email?")
                        .setPositiveButton("Yes", (dialog, which) -> {
                            // Return to the previous screen (e.g., main inbox)
                            finish();
                        })
                        .setNegativeButton("No", (dialog, which) -> {
                            dialog.dismiss(); // Just close the popup and stay
                        })
                        .show();


        /*    String to = editTextTo.getText().toString().trim();
            String subject = editTextSubject.getText().toString().trim();
            String body = editTextBody.getText().toString().trim();

            DraftViewModel draftViewModel = new ViewModelProvider(this).get(DraftViewModel.class);
            Draft draft = new Draft(0, subject, body, to, userId, System.currentTimeMillis());

            draftViewModel.createDraft(draft, token);
            Toast.makeText(this, "Draft saved", Toast.LENGTH_SHORT).show();
            finish();*/
        });

        //btnAttach.setOnClickListener(v -> {
        //    Intent intent = new Intent(Intent.ACTION_GET_CONTENT);
          //  intent.setType("*/*");
           // intent.addCategory(Intent.CATEGORY_OPENABLE);
           // startActivityForResult(Intent.createChooser(intent, "Select Attachment"), PICK_FILE_REQUEST_CODE);
        //});

        sendButton.setOnClickListener(v -> {
            String to = editTextTo.getText().toString().trim();
            String subject = editTextSubject.getText().toString().trim();
            String body = editTextBody.getText().toString().trim();

            if (to.isEmpty()) {
                editTextTo.setError("Recipient required");
                return;
            }


            //TODO: develop one more endPoint to send mail by emails
            Mail mail = new Mail(to,subject,body);
            mailViewModel.sendMail(token, mail);
            Toast.makeText(this, "Mail sent to: " + to, Toast.LENGTH_SHORT).show();
            finish();
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == PICK_FILE_REQUEST_CODE && resultCode == RESULT_OK && data != null) {
            Uri fileUri = data.getData();
            if (fileUri != null) {
                attachedFiles.add(fileUri);
                Toast.makeText(this, "File attached: " + fileUri.getLastPathSegment(), Toast.LENGTH_SHORT).show();
            }
        }
    }
}