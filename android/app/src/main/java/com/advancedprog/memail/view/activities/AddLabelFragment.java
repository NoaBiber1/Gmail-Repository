/*
package com.advancedprog.memail.view.activities;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.advancedprog.memail.R;
import com.advancedprog.memail.model.entity.Label;
import com.advancedprog.memail.model.entity.Token;
import com.advancedprog.memail.viewmodel.LabelViewModel;
import com.advancedprog.memail.viewmodel.TokenViewModel;

public class AddLabelFragment extends Fragment {

    private EditText inputLabelName;
    private Button btnAdd, btnCancel;
    private LabelViewModel labelViewModel;
    private String userId;
    private Token token;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_add_label, container, false);

        inputLabelName = view.findViewById(R.id.inputLabelName);
        btnAdd = view.findViewById(R.id.btnAddLabel);
        btnCancel = view.findViewById(R.id.btnCancel);

        labelViewModel = new ViewModelProvider(requireActivity()).get(LabelViewModel.class);
        TokenViewModel tokenViewModel = new ViewModelProvider(requireActivity()).get(TokenViewModel.class);

        SharedPreferences prefs = requireContext().getSharedPreferences("MyAppPrefs", Context.MODE_PRIVATE);
        userId = prefs.getString("userId", "-1");

        //Get token from viewmodel
        tokenViewModel.getTokens().observe(getViewLifecycleOwner(), t -> {
            token = t;
        });

        btnAdd.setOnClickListener(v -> {
            String labelName = inputLabelName.getText().toString().trim();
            if (labelName.isEmpty()) {
                inputLabelName.setError("Enter label name");
                return;
            }
            if (userId.equals("-1")) {
                inputLabelName.setError("User not logged in");
                return;
            }
            if (token == null) { //Waiting for a token
                inputLabelName.setError("Please wait");
                return;
            }
            Label newLabel = new Label(0, labelName, userId);
            labelViewModel.createLabel(newLabel, userId, token);
            requireActivity().getSupportFragmentManager().popBackStack();
        });

        btnCancel.setOnClickListener(v -> requireActivity().getSupportFragmentManager().popBackStack());

        return view;
    }
}*/
