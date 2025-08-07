package com.advancedprog.memail.view.activities.login;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

import com.advancedprog.memail.R;

import androidx.lifecycle.ViewModelProvider;

import com.advancedprog.memail.model.entity.User;
import com.advancedprog.memail.view.activities.mail.MailListActivity;
import com.advancedprog.memail.viewmodel.TokenViewModel;

public class EnterPasswordActivity extends AppCompatActivity {
    private EditText passwordEditText;
    private Button nextButton;
    private String email;
    private TokenViewModel tokenViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_enterpassword);

        tokenViewModel = new ViewModelProvider(this).get(TokenViewModel.class);

        this.email = getIntent().getStringExtra("email");  //Get the email from the previous activity
        this.passwordEditText = findViewById(R.id.passwordEditText);
        this.nextButton = findViewById(R.id.nextButton);

        nextButton.setOnClickListener(v -> {
            String password = passwordEditText.getText().toString().trim();

            if (!password.isEmpty()) {
                User user = new User(email, password);
                tokenViewModel.login(user);
            } else {
                passwordEditText.setError("Enter password");
            }
        });

        tokenViewModel.getTokens().observe(this, token -> {
            if (token != null && token.getAccessToken() != null) {
                SharedPreferences prefs = getSharedPreferences("MyAppPrefs", Context.MODE_PRIVATE);
                prefs.edit().putString("userId", String.valueOf(token.getOwnerId())).apply();

                Intent mainIntent = new Intent(this, MailListActivity.class);
                mainIntent.putExtra("token", token);
                Log.d("Enter Password activity", "token = " + token);
                Log.d("Enter Password activity", "ownerId = " + token.getOwnerId());
                mainIntent.putExtra("userId", token.getOwnerId());
                startActivity(mainIntent);
                finish();
            } else {
                passwordEditText.setError("Invalid credentials");
            }
        });
    }
}