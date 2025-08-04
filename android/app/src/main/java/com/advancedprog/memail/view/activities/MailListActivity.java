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

        token = (Token) getIntent().getSerializableExtra("token");
        userId = getIntent().getIntExtra("userId", -1);
        recyclerView = findViewById(R.id.recyclerViewMails);
        searchInput = findViewById(R.id.editTextSearch);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new MailListAdapter(new ArrayList<>(), token);
        recyclerView.setAdapter(adapter);

        mailViewModel = new ViewModelProvider(this).get(MailViewModel.class);

        // Get token and user ID from intent
        token = (Token) getIntent().getSerializableExtra("token");
        userId = getIntent().getIntExtra("userId", -1);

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
        FloatingActionButton fab = findViewById(R.id.fabCompose);

        fab.setOnClickListener(view -> {
            Intent intent = new Intent(MailListActivity.this, ComposeMailActivity.class);
            intent.putExtra("token", token);
            intent.putExtra("userId", userId);
            startActivity(intent);
        });

        ImageButton userButton = findViewById(R.id.buttonUser);

        userButton.setOnClickListener(v -> {
            PopupMenu popup = new PopupMenu(MailListActivity.this, userButton);
            popup.getMenuInflater().inflate(R.menu.user_menu, popup.getMenu());
            popup.setOnMenuItemClickListener(item -> {
                if (item.getItemId() == R.id.menu_logout) {
                    Intent intent = new Intent(MailListActivity.this, EnterMailActivity.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);
                    finish();
                    return true;
                }
                return false;
            });
            popup.show();
        });
    }

    public void loadMailsByFolder(int userId, String folder) {
        Mail query = new Mail(userId, folder);
        mailViewModel.getAllMails(token, query);
    }

    public void loadMailsByLabel(int userId, Integer labelId) {
        Mail query = new Mail(userId, labelId);
        mailViewModel.getMailsForLabel(token, query);
    }
}

