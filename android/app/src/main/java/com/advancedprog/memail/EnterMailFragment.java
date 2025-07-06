package com.advancedprog.memail;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.advancedprog.memail.R;

public class EnterMailFragment extends Fragment {

    private EditText emailEditText;
    private Button createAccountButton;
    private Button nextButton;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragmant_entermail, container, false);
    }


    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        emailEditText = view.findViewById(R.id.emailEditText);
        createAccountButton = view.findViewById(R.id.createAccountButton);
        nextButton = view.findViewById(R.id.nextButton);

        createAccountButton.setOnClickListener(v -> { //Move to register page
            Intent intent = new Intent(requireActivity(), RegisterPageActivity.class);
            startActivity(intent);
        });

        nextButton.setOnClickListener(v -> {
            String email = emailEditText.getText().toString().trim();

            if (isValidEmail(email)) {
                EnterPasswordFragment passwordFragment = EnterPasswordFragment.newInstance(email);

                requireActivity().getSupportFragmentManager()
                        .beginTransaction()
                        .replace(R.id.fragment_container, passwordFragment)
                        .addToBackStack(null)
                        .commit();

            } else {
                emailEditText.setError("Please enter a valid email");
                Toast.makeText(requireContext(), "Invalid email", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private boolean isValidEmail(CharSequence email) {
        return email != null && Patterns.EMAIL_ADDRESS.matcher(email).matches();
    }
}