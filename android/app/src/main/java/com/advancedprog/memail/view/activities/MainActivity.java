package com.advancedprog.memail.view.activities;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

import com.advancedprog.memail.R;
import com.advancedprog.memail.view.activities.login.EnterMailActivity;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Intent intent = new Intent(this, EnterMailActivity.class);
        startActivity(intent);
    }
}