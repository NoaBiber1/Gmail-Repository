package com.advancedprog.memail.view.activities;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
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
    private String userId = "-1";
    private Token token;

    @Nullable
    @Override
    public android.view.View onCreateView(@NonNull android.view.LayoutInflater inflater,
                                          @Nullable android.view.ViewGroup container,
                                          @Nullable Bundle savedInstanceState) {

        Log.d("AddLabelFragment", "onCreateView called");

        android.view.View view = inflater.inflate(R.layout.fragment_add_label, container, false);

        inputLabelName = view.findViewById(R.id.inputLabelName);
        btnAdd = view.findViewById(R.id.btnAddLabel);
        Log.d("AddLabelFragment", "btnAdd enabled = " + btnAdd.isEnabled());
        btnCancel = view.findViewById(R.id.btnCancel);

        labelViewModel = new ViewModelProvider(requireActivity()).get(LabelViewModel.class);
        TokenViewModel tokenViewModel = new ViewModelProvider(requireActivity()).get(TokenViewModel.class);

        btnAdd.setEnabled(false);

        tokenViewModel.getTokens().observe(getViewLifecycleOwner(), t -> {
            token = t;
            if (token != null) {
                userId = String.valueOf(token.getOwnerId());
                Log.d("AddLabelFragment", "Token observed, userId set to: " + userId);
                btnAdd.setEnabled(true);
            } else {
                Log.d("AddLabelFragment", "Token is null");
                btnAdd.setEnabled(false);
                userId = "-1";
            }
        });

        btnAdd.setOnClickListener(v -> {
            Log.d("AddLabelFragment", "Add button clicked");

            String labelName = inputLabelName.getText().toString().trim();
            Log.d("AddLabelFragment", "Entered label name: " + labelName);

            if (labelName.isEmpty()) {
                inputLabelName.setError("Enter label name");
                Log.d("AddLabelFragment", "Label name is empty");
                return;
            }
            if ("-1".equals(userId) || userId == null) {
                inputLabelName.setError("User not logged in");
                Log.d("AddLabelFragment", "User not logged in or invalid userId");
                return;
            }
            if (token == null) {
                inputLabelName.setError("Please wait");
                Log.d("AddLabelFragment", "Token is null, waiting...");
                return;
            }

            btnAdd.setEnabled(false);

            Label newLabel = new Label(0, labelName, userId);
            Log.d("AddLabelFragment", "Creating label: " + newLabel);

            labelViewModel.createLabel(newLabel, userId, token, success -> {
                Log.d("AddLabelFragment", "Label creation callback: success = " + success);
                if (success) {
                    Log.d("AddLabelFragment", "Label added successfully, refreshing list...");
                    requireActivity().runOnUiThread(() -> {
                        requireActivity().getSupportFragmentManager().popBackStack();
                        labelViewModel.refreshFromServer(userId, token);
                    });
                } else {
                    Log.d("AddLabelFragment", "Label creation failed");
                    requireActivity().runOnUiThread(() -> {
                        btnAdd.setEnabled(true);
                        inputLabelName.setError("Failed to create label");
                    });
                }
            });
        });

        btnCancel.setOnClickListener(v -> {
            Log.d("AddLabelFragment", "Cancel button clicked");
            requireActivity().getSupportFragmentManager().popBackStack();
        });

        return view;
    }
}