package com.advancedprog.memail.view.activities;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import com.advancedprog.memail.R;

public class EnterNameActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_enter_name);

        Button chooseNameBtn = findViewById(R.id.chooseNameBtn);

        chooseNameBtn.setOnClickListener(view -> {
            EditText chooseName = findViewById(R.id.chooseName);
            EditText chooseSurname = findViewById(R.id.chooseSurname);
            String firstName = chooseName.getText().toString();
            String surname =  chooseSurname.getText().toString();
            String fullName;

            //no name entered scenario, a fitting warning will be shown
            if(firstName.isEmpty()) {
                chooseName.setError("Enter first name");
            } else { //valid name chosen scenario
                fullName = this.createFullName(firstName, surname);
                getIntent().putExtra("name", fullName);
                setResult(RESULT_OK, getIntent());
                finish();
            }
        });
    }

    //creates the full name's string based on the user input
    private String createFullName(String firstName, String surname) {
        if(surname.isEmpty()) {
            return firstName;
        } else {
            return firstName + " " + surname;
        }
    }
}