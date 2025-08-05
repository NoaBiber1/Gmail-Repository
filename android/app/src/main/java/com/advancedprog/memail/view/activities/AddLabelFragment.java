package com.advancedprog.memail.view.activities;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.advancedprog.memail.R;
import com.advancedprog.memail.model.entity.Label;
import com.advancedprog.memail.model.entity.Token;
import com.advancedprog.memail.model.api.LabelAPI;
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
    public android.view.View onCreateView(@NonNull android.view.LayoutInflater inflater,
                                          @Nullable android.view.ViewGroup container,
                                          @Nullable Bundle savedInstanceState) {

        android.view.View view = inflater.inflate(R.layout.fragment_add_label, container, false);

        inputLabelName = view.findViewById(R.id.inputLabelName);
        btnAdd = view.findViewById(R.id.btnAddLabel);
        btnCancel = view.findViewById(R.id.btnCancel);

        labelViewModel = new ViewModelProvider(requireActivity()).get(LabelViewModel.class);
        TokenViewModel tokenViewModel = new ViewModelProvider(requireActivity()).get(TokenViewModel.class);

        SharedPreferences prefs = requireContext().getSharedPreferences("MyAppPrefs", Context.MODE_PRIVATE);
        userId = prefs.getString("userId", "-1");

        btnAdd.setEnabled(false);

        tokenViewModel.getTokens().observe(getViewLifecycleOwner(), t -> {
            token = t;
            btnAdd.setEnabled(token != null);
        });

        btnAdd.setOnClickListener(v -> {
            String labelName = inputLabelName.getText().toString().trim();
            if (labelName.isEmpty()) {
                inputLabelName.setError("Enter label name");
                return;
            }
            if ("-1".equals(userId)) {
                inputLabelName.setError("User not logged in");
                return;
            }
            if (token == null) {
                inputLabelName.setError("Please wait");
                return;
            }

            btnAdd.setEnabled(false);

            Label newLabel = new Label(0, labelName, userId);

            labelViewModel.createLabel(newLabel, userId, token, new LabelAPI.LabelCreateCallback() {
                @Override
                public void onComplete(boolean success) {
                    if (success) {
                        requireActivity().runOnUiThread(() -> {
                            requireActivity().getSupportFragmentManager().popBackStack();
                            labelViewModel.refreshFromServer(userId, token);
                        });
                    } else {
                        requireActivity().runOnUiThread(() -> {
                            btnAdd.setEnabled(true);
                            inputLabelName.setError("Failed to create label");
                        });
                    }
                }
            });
        });

        btnCancel.setOnClickListener(v -> requireActivity().getSupportFragmentManager().popBackStack());

        return view;
    }
}