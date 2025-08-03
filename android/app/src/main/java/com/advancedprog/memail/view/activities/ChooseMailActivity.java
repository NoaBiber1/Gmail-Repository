package com.advancedprog.memail.view.activities;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;

import java.util.regex.Matcher;

import com.advancedprog.memail.R;
import com.advancedprog.memail.model.api.UserAPI;
import com.advancedprog.memail.model.helpers.ValidateMailSelection;

public class ChooseMailActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_choose_mail);

        Button btn = findViewById(R.id.chooseMailBtn);
        btn.setOnClickListener(view -> {
            EditText chooseMail = findViewById(R.id.chooseMail);
            String mail = chooseMail.getText().toString();
            //using java's regex library, we check if the chosen mail is valid (syntax wise)
            Matcher m = Patterns.EMAIL_ADDRESS.matcher(mail);
            boolean isSyntaxValid = m.matches();
            String invalidSyntaxMsg = "Sorry, only letters (a-z), numbers (0-9), and periods (.) are allowed.";
            String mailTakenMsg = "That mail address is taken. Try another.";
            UserAPI api = UserAPI.getUserAPI();

            if (!isSyntaxValid) {
                chooseMail.setError(invalidSyntaxMsg);
            }

            //checks with the server if the mail address is already taken
            api.isAddressTaken(new ValidateMailSelection(mail));
            if(api.isTaken()) {
                chooseMail.setError(mailTakenMsg);
            }

            if (isSyntaxValid && !api.isTaken()) {
                getIntent().putExtra("username", mail);
                setResult(RESULT_OK, getIntent());

                //starts the next activity and passes current and previous data
                Intent intent = new Intent(this, ChoosePassActivity.class);
                intent.putExtras(getIntent());
                startActivity(intent);
                finish();
            }
        });
    }
}