package com.advancedprog.memail.view.activities.mail;

import android.os.Bundle;
import android.util.Log;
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
import com.advancedprog.memail.model.entity.Token;
import com.advancedprog.memail.viewmodel.LabelViewModel;

public class AddLabelFragment extends Fragment {

    private EditText inputLabelName;
    private LabelViewModel labelViewModel;
    private String userId = "-1";
    private Token token = null;

    public static AddLabelFragment newInstance(Token token, String userId) {
        AddLabelFragment fragment = new AddLabelFragment();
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
        View view = inflater.inflate(R.layout.fragment_add_label, container, false);
        Button btnAdd = view.findViewById(R.id.btnAddLabel);
        Button btnCancel = view.findViewById(R.id.btnCancel);

        inputLabelName = view.findViewById(R.id.inputLabelName);
        labelViewModel = new ViewModelProvider(requireActivity()).get(LabelViewModel.class);

        btnAdd.setOnClickListener(v -> {
            String labelName = inputLabelName.getText().toString().trim();
            if (labelName.isEmpty()) {
                inputLabelName.setError("Enter label name");
                return;
            }

            if ("-1".equals(userId) || token == null) {
                inputLabelName.setError("User not logged in");
                Log.e("AddLabelFragment", "Token or userId not available");
                return;
            }

            labelViewModel.createLabel(labelName, token, success -> {
                if (success) {
                    requireActivity().runOnUiThread(() -> {
                        requireActivity().getSupportFragmentManager().popBackStack();
                        labelViewModel.refreshFromServer(userId, token);
                    });
                } else {
                    requireActivity().runOnUiThread(() -> inputLabelName.setError("Failed to create label"));
                }
            });
        });

        btnCancel.setOnClickListener(v -> requireActivity().getSupportFragmentManager().popBackStack());

        return view;
    }
}