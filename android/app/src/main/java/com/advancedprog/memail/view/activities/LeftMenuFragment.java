package com.advancedprog.memail.view.activities;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.advancedprog.memail.R;
import com.advancedprog.memail.adapters.LabelListAdapter;
import com.advancedprog.memail.model.entity.LabelMenuItem;
import com.advancedprog.memail.model.entity.Token;
import com.advancedprog.memail.viewmodel.LabelViewModel;
import com.advancedprog.memail.viewmodel.TokenViewModel;

import java.util.ArrayList;
import java.util.List;

public class LeftMenuFragment extends Fragment {

    private RecyclerView recyclerView;
    private LabelListAdapter adapter;
    private List<LabelMenuItem> fixedFolders = new ArrayList<>();
    private LabelViewModel labelViewModel;
    private String userId;
    private Token token;
    private Button addLabelButton;

    // Factory method to create a new instance with token + userId
    public static LeftMenuFragment newInstance(Token token, String userId) {
        LeftMenuFragment fragment = new LeftMenuFragment();
        Bundle args = new Bundle();
        args.putSerializable("token", token);
        args.putString("userId", userId);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        if (getArguments() != null) {
            token = (Token) getArguments().getSerializable("token");
            userId = getArguments().getString("userId");
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_label_menu, container, false);

        recyclerView = view.findViewById(R.id.recyclerViewLabels);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new LabelListAdapter();
        recyclerView.setAdapter(adapter);

        addLabelButton = view.findViewById(R.id.addLabelButton);
        addLabelButton.setOnClickListener(v -> {
            Fragment addLabelFragment = AddLabelFragment.newInstance(token, userId);
            requireActivity().getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.leftMenuContainer, addLabelFragment)
                    .addToBackStack(null)
                    .commit();
        });

        fixedFolders = new ArrayList<>();
        fixedFolders.add(new LabelMenuItem("Inbox"));
        fixedFolders.add(new LabelMenuItem("Favorites"));
        fixedFolders.add(new LabelMenuItem("Spam"));
        fixedFolders.add(new LabelMenuItem("Drafts"));
        fixedFolders.add(new LabelMenuItem("Sent"));

        labelViewModel = new ViewModelProvider(requireActivity()).get(LabelViewModel.class);
        Log.d("LeftMenuFragment", "userId used for getLabels = " + userId);

        labelViewModel.getLabels(userId).observe(getViewLifecycleOwner(), labelsFromRoom -> {
            List<LabelMenuItem> allItems = new ArrayList<>(fixedFolders); // רשימה חדשה כל פעם

            if (labelsFromRoom != null) {
                Log.d("LeftMenuFragment", "labelsFromRoom = " + labelsFromRoom);

                for (var label : labelsFromRoom) {
                    Log.d("LeftMenuFragment", "label name = " + label.getName() + ", userId = " + label.getUserId());

                    allItems.add(new LabelMenuItem(label));
                }
            }

            adapter.setItems(allItems);
        });

        adapter.setOnLabelClickListener(item -> {
            if (item.getType() == LabelMenuItem.TYPE_FIXED_FOLDER) {
                String folder = item.getName();
                ((MailListActivity) requireActivity()).loadMailsByFolder(userId, folder);
            } else {
                String labelId = item.getLabel().getId();
                ((MailListActivity) requireActivity()).loadMailsByLabel(userId, labelId);
            }
        });

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        TokenViewModel tokenViewModel = new ViewModelProvider(requireActivity()).get(TokenViewModel.class);
        tokenViewModel.getTokens().observe(getViewLifecycleOwner(), t -> {
            if (t != null && !"-1".equals(userId)) {
                labelViewModel.refreshFromServer(userId, t);
            }
        });
    }

}