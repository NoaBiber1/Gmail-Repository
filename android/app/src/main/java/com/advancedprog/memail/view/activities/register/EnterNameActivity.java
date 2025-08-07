package com.advancedprog.memail.view.activities.register;

import android.app.Activity;
import android.content.Intent;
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
            boolean isDone = false;

            //no name entered scenario, a fitting warning will be shown
            if(firstName.isEmpty()) {
                chooseName.setError("Enter first name");
            } else { //valid name chosen scenario
                getIntent().putExtra("name", firstName);
                if(!surname.isEmpty()) {
                    getIntent().putExtra("surname", firstName);
                }
                setResult(RESULT_OK, getIntent());
                isDone = true;
            }
            if(isDone) {
                Intent intent = new Intent(this, DateAndGenActivity.class);
                intent.putExtras(getIntent());
                startActivity(intent);
                finish();
            }
        });
    }
}