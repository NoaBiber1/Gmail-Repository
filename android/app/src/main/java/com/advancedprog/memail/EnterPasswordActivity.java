package com.advancedprog.memail;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.advancedprog.memail.model.entity.User;
import com.advancedprog.memail.viewmodel.TokenViewModel;

public class EnterPasswordActivity extends AppCompatActivity {
/*    private EditText passwordEditText;
    private Button nextButton;
    private String email;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_enterpassword);

        //tokenViewModel = new ViewModelProvider(this).get(TokenViewModel.class);
        Intent intent = getIntent();

        this.email = intent.getStringExtra("email"); //Get the email from the previous activity
        this.passwordEditText=findViewById(R.id.passwordEditText);
        this.nextButton=findViewById(R.id.nextButton);

        nextButton.setOnClickListener(v -> {
            String password = passwordEditText.getText().toString().trim();

            if (!password.isEmpty()) {
                //User user = new User(this.email, password);  //todo check
                //tokenViewModel.login(user);  //todo check
            } else {
                passwordEditText.setError("Enter password");
            }
        });

//        tokenViewModel.getTokens().observe(this, token -> {
//            if (token != null && token.getToken() != null) {
//                Intent mainIntent = new Intent(this, MainPageActivity.class);
//                mainIntent.putExtra("token", token.getToken());
//                startActivity(mainIntent);
//                finish();
//            } else {
//                passwordEditText.setError("Invalid credentials");
//            }
//        });

    }*/
}