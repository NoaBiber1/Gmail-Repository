package com.advancedprog.memail.view.activities.register;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;

import java.util.regex.Matcher;

import com.advancedprog.memail.model.helpers.MeMailApplication;
import com.advancedprog.memail.R;
import com.advancedprog.memail.model.helpers.ValidateMailSelection;
import com.advancedprog.memail.model.route.UserRoute;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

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

            if (!isSyntaxValid) {
                chooseMail.setError(invalidSyntaxMsg);
                return;
            }

            UserRoute route = MeMailApplication.getRetrofit().create(UserRoute.class);
            //checks with the server if the mail address is already taken
            Call<Void> call = route.isAddressTaken(new ValidateMailSelection(mail));
            call.enqueue(new Callback<>() {
                @Override
                public void onResponse(@NonNull Call<Void> call, @NonNull Response<Void> response) {
                    //address is already taken scenario
                    if (!response.isSuccessful()) {
                        chooseMail.setError(mailTakenMsg);
                        return;
                    }
                    //address is available scenario
                    Intent intent = new Intent(ChooseMailActivity.this,
                            ChoosePassActivity.class);
                    intent.putExtras(getIntent());
                    intent.putExtra("username", mail);
                    startActivity(intent);
                    finish();
                }

                @Override
                public void onFailure(@NonNull Call<Void> call, @NonNull Throwable t) {
                    Toast.makeText(ChooseMailActivity.this,
                        "Network error, please try again",
                        Toast.LENGTH_SHORT).show();
                }
            });
        });
    }
}