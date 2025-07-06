package com.advancedprog.memail.view.activities;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;

import com.advancedprog.memail.R;
import com.advancedprog.memail.model.helpers.Date;

public class DateAndGenActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_date_and_gen);

        Intent intent = new Intent(this, EnterNameActivity.class);
        startActivity(intent);

        Button dateAndGenBtn = findViewById(R.id.dateAndGenBtn);
        dateAndGenBtn.setOnClickListener(view -> {
            TextView chooseDay = findViewById(R.id.chooseDay);
            Spinner chooseMonth = findViewById(R.id.chooseMonth);
            TextView chooseYear = findViewById(R.id.chooseYear);
            Spinner chooseGender = findViewById(R.id.chooseGender);
            int day = textViewToNum(chooseDay), year = textViewToNum(chooseYear);
            int month = Date.monthToNum(chooseMonth.getSelectedItem().toString());
            boolean isDateValid = Date.validateDate(day, month, year);
            String noGenSelected = "Select your gender", gender = chooseGender.getSelectedItem().toString();

            //valid input scenario
            if (isDateValid && !gender.equals(noGenSelected)) {
                getIntent().putExtra("birthDay", day);
                getIntent().putExtra("birthMonth", month);
                getIntent().putExtra("birthYear", year);
                getIntent().putExtra("gender", gender);
                setResult(RESULT_OK, getIntent());
                finish();
            }
            //invalid date and gender scenario
            if (!isDateValid && gender.equals(noGenSelected)) {
                chooseYear.setError("Please enter a valid date and gender");
            } else {
                //invalid date scenario
                if (!isDateValid) {
                    chooseYear.setError("Please enter a valid date");
                }
                //invalid gender scenario
                else if (gender.equals(noGenSelected)) {
                    chooseYear.setError("Please select a gender");
                }
            }
        });
    }

    //converts decimal TextView input value to an integer
    private int textViewToNum(TextView tv) {
        String input = tv.getText().toString();
        int error = -1;

        //no input given scenario
        if (input.isEmpty()) {
            return error;
        }
        return Integer.parseInt(input);
    }
}