package com.advancedprog.memail.view.activities.register;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;

import com.advancedprog.memail.R;
import com.advancedprog.memail.model.helpers.Date;
import com.advancedprog.memail.view.adapters.HintAdapter;

public class DateAndGenActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_date_and_gen);

        //we set our hint adapters
        Spinner chooseMonth = findViewById(R.id.chooseMonth);
        Spinner chooseGender = findViewById(R.id.chooseGender);

        String[] months = getResources().getStringArray(R.array.month_options);
        String[] genders = getResources().getStringArray(R.array.gender_options);

        HintAdapter monthHintAdapter = new HintAdapter(this, months);
        HintAdapter genderHintAdapter = new HintAdapter(this, genders);

        chooseMonth.setAdapter(monthHintAdapter);
        chooseGender.setAdapter(genderHintAdapter);

        Button dateAndGenBtn = findViewById(R.id.dateAndGenBtn);
        //user wish to proceed to next registration page scenario
        dateAndGenBtn.setOnClickListener(view -> {
            TextView chooseDay = findViewById(R.id.chooseDay);
            TextView chooseYear = findViewById(R.id.chooseYear);

            int day = textViewToNum(chooseDay), year = textViewToNum(chooseYear);
            int month = Date.monthToNum(chooseMonth.getSelectedItem().toString());
            boolean isDateValid = Date.validateDate(day, month, year);
            String noGenSelected = "Select your gender", gender = chooseGender.getSelectedItem().toString();

            //valid input scenario
            if (isDateValid && !gender.equals(noGenSelected)) {
                getIntent().putExtra("day", day);
                getIntent().putExtra("month", month);
                getIntent().putExtra("year", year);
                getIntent().putExtra("gender", gender);
                setResult(RESULT_OK, getIntent());

                //starts the next activity and passes current and previous data
                Intent intent = new Intent(this, ChooseMailActivity.class);
                intent.putExtras(getIntent());
                startActivity(intent);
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