package com.advancedprog.memail.view.activities;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.advancedprog.memail.R;
import com.advancedprog.memail.adapters.MailListAdapter;
import com.advancedprog.memail.model.entity.Mail;
import com.advancedprog.memail.model.entity.Token;
import com.advancedprog.memail.view.ComposeMailActivity;
import com.advancedprog.memail.viewmodel.MailViewModel;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

import android.widget.ImageButton;
import android.widget.PopupMenu;

public class MailListActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private MailListAdapter adapter;
    private MailViewModel mailViewModel;
    private EditText searchInput;

    private Token token;
    private int userId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mail_list);

        recyclerView = findViewById(R.id.recyclerViewMails);
        searchInput = findViewById(R.id.editTextSearch);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new MailListAdapter(new ArrayList<>());
        recyclerView.setAdapter(adapter);

        mailViewModel = new ViewModelProvider(this).get(MailViewModel.class);

        // Get token and user ID from intent
        String jwtToken = getIntent().getStringExtra("token");
        userId = getIntent().getIntExtra("userId", -1);
        token = new Token(0, jwtToken, 0, System.currentTimeMillis() + 3600000);

        // Observe mails
        mailViewModel.getAll().observe(this, mails -> {
            if (mails != null) {
                adapter.setMails(mails);
            }
        });

        // Initial load
        mailViewModel.getAllMails(token, new Mail());

        // Search listener
        searchInput.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {}

            @Override
            public void afterTextChanged(Editable editable) {
                String query = editable.toString();
                if (query.isEmpty()) {
                    mailViewModel.getAllMails(token, new Mail());
                } else {
                    mailViewModel.searchMails(token, query, null);
                }
            }
        });
        FloatingActionButton fab = findViewById(R.id.fabCompose);  // ← חדש

        fab.setOnClickListener(view -> {
            Intent intent = new Intent(MailListActivity.this, ComposeMailActivity.class); // החלף לשם הפעילות שלך
            intent.putExtra("token", jwtToken);
            intent.putExtra("userId", userId);
            startActivity(intent);
        });

        ImageButton userButton = findViewById(R.id.buttonUser);

        userButton.setOnClickListener(v -> {
            PopupMenu popup = new PopupMenu(MailListActivity.this, userButton);
            popup.getMenuInflater().inflate(R.menu.user_menu, popup.getMenu());
            popup.setOnMenuItemClickListener(item -> {
                if (item.getItemId() == R.id.menu_logout) {
                    // TODO:go back to login
                    Toast.makeText(MailListActivity.this, "Logout, in future will go back to login", Toast.LENGTH_SHORT).show();
                    /*Intent intent = new Intent(MailListActivity.this, LoginActivity.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);
                    return true;*/
                }
                return false;
            });
            popup.show();
        });


    }

}

