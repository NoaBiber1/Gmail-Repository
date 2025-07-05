package com.advancedprog.memail.view;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;

import com.advancedprog.memail.R;

public class DateAndGenActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_date_and_gen);

        Button dateAndGenBtn = findViewById(R.id.dateAndGenBtn);
        dateAndGenBtn.setOnClickListener(view -> {
            TextView chooseBirthday = findViewById(R.id.chooseBirthday);
            Spinner chooseGender = findViewById(R.id.chooseGender);
            String birthday = chooseBirthday.getText().toString();
            String gender = chooseGender.getSelectedItem().toString();
            String noGenderChosen = "Select your gender";


        });
    }
}