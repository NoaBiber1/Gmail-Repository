package com.advancedprog.memail.view.activities.login;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.advancedprog.memail.R;
import com.advancedprog.memail.view.activities.register.EnterNameActivity;

public class EnterMailActivity extends AppCompatActivity {

   private boolean isValidEmail(CharSequence email) {
        return email != null && Patterns.EMAIL_ADDRESS.matcher(email).matches();
    }

    private EditText emailEditText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_entermail);

        Button createAccountButton = findViewById(R.id.createAccountButton);
        Button nextButton = findViewById(R.id.nextButton);
        this.emailEditText = findViewById(R.id.emailEditText);

         createAccountButton.setOnClickListener(v -> { //Go to register page
            Intent intent = new Intent(EnterMailActivity.this, EnterNameActivity.class);
            startActivity(intent);
        });

        nextButton.setOnClickListener(v -> {
            String email = emailEditText.getText().toString().trim();

            if (isValidEmail(email)) { //Go to next screen
                Intent intent = new Intent(EnterMailActivity.this, EnterPasswordActivity.class);
                intent.putExtra("email", email); //Keep the mail to the next screen
                startActivity(intent);
            } else {
                emailEditText.setError("Please enter a valid email");
                Toast.makeText(EnterMailActivity.this, "Invalid email", Toast.LENGTH_SHORT).show();
            }
        });
    }
}