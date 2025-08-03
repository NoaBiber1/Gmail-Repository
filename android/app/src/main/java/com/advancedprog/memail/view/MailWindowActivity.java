package com.advancedprog.memail.view;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import com.advancedprog.memail.R;

public class MailWindowActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mail_window);

        TextView subject = findViewById(R.id.subject);
        TextView sender = findViewById(R.id.sender);
        TextView date = findViewById(R.id.date);
        TextView body = findViewById(R.id.body);

        Intent intent  = getIntent();
        String ogSubject = intent.getStringExtra("subject");
        String ogSender = intent.getStringExtra("sender");
        String ogDate = intent.getStringExtra("date");
        String ogBody = intent.getStringExtra("body");

        subject.setText(ogSubject);
        sender.setText(ogSender);
        date.setText(ogDate);
        body.setText(ogBody);
    }
}