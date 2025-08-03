package com.advancedprog.memail.view.activities;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import com.advancedprog.memail.R;
import com.advancedprog.memail.model.api.UserAPI;
import com.advancedprog.memail.model.entity.User;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ChoosePassActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_choose_pass);

        Intent intent = new Intent(this, ChooseMailActivity.class);
        startActivity(intent);

        Button btn = findViewById(R.id.choosePassBtn);
        btn.setOnClickListener(view -> {
            EditText choosePass = findViewById(R.id.choosePass);
            String chosenPass = choosePass.getText().toString();

            //valid password chosen scenario, we attempt to register the user
            if (isPassValid(chosenPass)) {
                getIntent().putExtra("password", chosenPass);
                setResult(RESULT_OK, getIntent());
                UserAPI.getUserAPI().register(new User(getIntent()));
                finish();
            } else { //invalid password chosen scenario
                String errorMsg = this.getError(chosenPass);

                choosePass.setError(errorMsg);
            }
        });
    }

    private boolean isPassValid(String password) {
        //requires at least 1 letter, 1 number 1 symbol. also 8-20 characters long
        String passRgx = "^(?=.*[A-Za-z])(?=.*\\d)(?=.*[\\x21-\\x2F\\x3A-\\x40\\x5B-\\x60\\x7B-\\x7E])[\\x21-\\x7E]{8,20}$";
        Pattern validPassRgx = Pattern.compile(passRgx);
        Matcher passMatcher = validPassRgx.matcher(password);

        return passMatcher.matches();
    }

    //returns the fitting error string for an invalid password
    private String getError(String password) {
        int minSize = 8, maxSize = 20;
        String tooLong = "Password is too long";
        String tooShort = "Password is too short";
        String invalidSyntax = "Password must contain at least 1 letter, 1 number and 1 symbol";

        if (password.length() < minSize) {
            return tooShort;
        } else if (password.length() > maxSize) {
            return tooLong;
        } else {
            return invalidSyntax;
        }
    }
}