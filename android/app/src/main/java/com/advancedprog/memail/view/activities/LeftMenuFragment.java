package com.advancedprog.memail.view.activities;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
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

import com.advancedprog.memail.adapters.LabelListAdapter;
import com.advancedprog.memail.model.entity.LabelMenuItem;
import com.advancedprog.memail.viewmodel.LabelViewModel;

import com.advancedprog.memail.R;

import java.util.ArrayList;
import java.util.List;

public class LeftMenuFragment extends Fragment {
    private RecyclerView recyclerView;
    private LabelListAdapter adapter;
    private List<LabelMenuItem> fixedFolders = new ArrayList<>();
    private LabelViewModel labelViewModel;
    private int userId;
    private Button addLabelButton;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_label_menu, container, false);

        SharedPreferences prefs = requireContext().getSharedPreferences("MyAppPrefs", Context.MODE_PRIVATE);
        userId = prefs.getInt("userId", -1);

        recyclerView = view.findViewById(R.id.recyclerViewLabels);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new LabelListAdapter();
        recyclerView.setAdapter(adapter);

        addLabelButton = view.findViewById(R.id.addLabelButton);
        addLabelButton.setOnClickListener(v -> {
            requireActivity().getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, new AddLabelFragment()) //todo create container at maillist activity xml
                    .addToBackStack(null)
                    .commit();
        });

        fixedFolders.add(new LabelMenuItem("Inbox"));
        fixedFolders.add(new LabelMenuItem("Favorites"));
        fixedFolders.add(new LabelMenuItem("Spam"));
        fixedFolders.add(new LabelMenuItem("Drafts"));
        fixedFolders.add(new LabelMenuItem("Sent"));

        labelViewModel = new ViewModelProvider(requireActivity()).get(LabelViewModel.class);
        labelViewModel.getLabels(userId).observe(getViewLifecycleOwner(), labelsFromRoom -> {
            List<LabelMenuItem> allItems = new ArrayList<>(fixedFolders);
            if (labelsFromRoom != null) {
                for (var label : labelsFromRoom) {
                    allItems.add(new LabelMenuItem(label));
                }
            }
            adapter.setItems(allItems);
        });

        adapter.setOnLabelClickListener(item -> {
            if (item.getType() == LabelMenuItem.TYPE_FIXED_FOLDER) {
                String folder = item.getName();
                ((MailListActivity) requireActivity()).loadMailsByFolder(folder);  //todo add method at maillist activity
            } else {
                int labelId = item.getLabel().getId();
                ((MailListActivity) requireActivity()).loadMailsByLabel(labelId); //todo add method at maillist activity
            }
        });

        return view;
    }
}