package com.advancedprog.memail.view.activities.mail;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.PopupMenu;
import android.util.Log;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.advancedprog.memail.R;
import com.advancedprog.memail.adapters.MailListAdapter;
import com.advancedprog.memail.model.entity.Mail;
import com.advancedprog.memail.model.entity.Token;
import com.advancedprog.memail.view.activities.login.EnterMailActivity;
import com.advancedprog.memail.viewmodel.MailViewModel;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class MailListActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private MailListAdapter adapter;
    private MailViewModel mailViewModel;
    private EditText searchInput;

    private Token token;
    private String userId;
    private Mail q = new Mail();
    private FrameLayout leftMenuContainer;
    private View overlayView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mail_list);

        // Get token and user ID from intent
        token = (Token) getIntent().getSerializableExtra("token");
        Log.d("TOKEN_DEBUG", "Token: " + token);

        userId = getIntent().getStringExtra("userId");
        recyclerView = findViewById(R.id.recyclerViewMails);
        searchInput = findViewById(R.id.editTextSearch);
        leftMenuContainer = findViewById(R.id.leftMenuContainer);
        overlayView = findViewById(R.id.overlayView);

        mailViewModel = new ViewModelProvider(this).get(MailViewModel.class);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new MailListAdapter(this, new ArrayList<>(), q, token, mailViewModel);
        recyclerView.setAdapter(adapter);

        ImageButton refreshButton = findViewById(R.id.buttonRefresh);
        refreshButton.setOnClickListener(v -> {
            Log.d("MAIL_REFRESH", "Manual refresh triggered");
            loadMailsByFolder(userId, "inbox");
        });


        // Observe mails
        mailViewModel.getAll().observe(this, mails -> {
            if (mails != null) {
                List<Token> tokens = new ArrayList<>();
                List<String> ids = new ArrayList<>();
                for(Mail mail : mails) {
                    tokens.add(token);
                    ids.add(mail.getId());
                }
                mailViewModel.findEnhancedList(tokens, ids);
                mailViewModel.getAllEnhanced().observe(this, enhMails -> {
                    adapter.setMails(enhMails);
                });
            }
        });

        // Initial load
        mailViewModel.getAllMails(token, q);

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

        ImageButton menuButton = findViewById(R.id.buttonMenu);

        menuButton.setOnClickListener(v -> {
            if (leftMenuContainer.getVisibility() == View.GONE) {
                getSupportFragmentManager().beginTransaction()
                        .replace(R.id.leftMenuContainer, LeftMenuFragment.newInstance(token, userId))
                        .commit();
                leftMenuContainer.setVisibility(View.VISIBLE);
                overlayView.setVisibility(View.VISIBLE);
            } else {
                getSupportFragmentManager().beginTransaction()
                        .remove(getSupportFragmentManager().findFragmentById(R.id.leftMenuContainer))
                        .commit();
                leftMenuContainer.setVisibility(View.GONE);
                overlayView.setVisibility(View.GONE);
            }
        });

        // Close menu if overlay clicked
        overlayView.setOnClickListener(v -> {
            getSupportFragmentManager().beginTransaction()
                    .remove(getSupportFragmentManager().findFragmentById(R.id.leftMenuContainer))
                    .commit();
            leftMenuContainer.setVisibility(View.GONE);
            overlayView.setVisibility(View.GONE);
        });
    }

    public void loadMailsByFolder(String userId, String folder) {
        Mail query = new Mail();

        folder = folder.toLowerCase();

        switch (folder) {
            case "inbox":
            case "sent":
            case "spam":
                query.setFolder(folder);
                query.setReceiver(userId);
                break;

            case "favorites":
                query.setFolder(null);
                query.setIsFavorite(true);
                query.setReceiver(userId);
                break;

            default:
                query.setFolder(folder);
                query.setReceiver(userId);
                break;
        } mailViewModel.getAllMails(token, query);
    }




    public void loadMailsByLabel(String userId, String labelId) {
        mailViewModel.getMailsForLabel(token, labelId);
    }
}