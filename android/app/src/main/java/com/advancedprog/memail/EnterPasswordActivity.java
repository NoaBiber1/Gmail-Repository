package com.advancedprog.memail;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class EnterPasswordActivity extends AppCompatActivity {
    private EditText passwordEditText;
    private Button nextButton;
    private String email;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_enterpassword);

        Intent intent = getIntent();

        this.email = intent.getStringExtra("email"); //Get the email from the previous activity
        this.passwordEditText=findViewById(R.id.passwordEditText);
        this.nextButton=findViewById(R.id.nextButton);
    }
}
