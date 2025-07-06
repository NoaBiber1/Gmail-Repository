package com.advancedprog.memail.view.activities;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;

import java.util.regex.Matcher;

import com.advancedprog.memail.R;

public class ChooseMailActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_choose_mail);

        Intent intent = new Intent(this, DateAndGenActivity.class);
        startActivity(intent);

        Button btn = findViewById(R.id.chooseMailBtn);
        btn.setOnClickListener(view -> {
            EditText chooseMail = findViewById(R.id.chooseMail);
            String mail = chooseMail.getText().toString();
            //using java's regex library, we check if the chosen mail is valid (syntax wise)
            Matcher m = Patterns.EMAIL_ADDRESS.matcher(mail);
            boolean isSyntaxValid = m.matches(), isTaken = false;
            String invalidSyntaxMsg = "Sorry, only letters (a-z), numbers (0-9), and periods (.) are allowed.";
            String mailTakenMsg = "That mail address is taken. Try another.";

            if (isSyntaxValid && !isTaken) {
                getIntent().putExtra("username", mail);
                setResult(RESULT_OK, getIntent());
                finish();
            }
            if (!isSyntaxValid) {
                chooseMail.setError(invalidSyntaxMsg);
            } else if(isTaken) { //TODO: check if a mail address is already taken via server
                chooseMail.setError(mailTakenMsg);
            }
        });
    }
}