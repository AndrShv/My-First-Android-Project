package com.example.myfirstandroidjavaapplication;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.core.content.ContextCompat;

import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.myfirstandroidjavaapplication.databinding.FragmentInputBinding;
import com.google.android.material.snackbar.Snackbar;

import java.util.Objects;

public class InputFragment extends Fragment {

    private FragmentInputBinding binding;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentInputBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        binding.buttonGreet.setOnClickListener(v -> {
            String name = binding.editTextName.getText().toString().trim();
            if (!name.isEmpty()) {
                Toast.makeText(getContext(), "Hello, " + name + "!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(getContext(), "Please enter your name", Toast.LENGTH_SHORT).show();
            }
        });


        binding.buttonSave.setOnClickListener(v -> {
            String name = binding.editTextName.getText().toString().trim();
            if (!name.isEmpty()){
                SharedPreferences sharedPreferences = Objects.requireNonNull(getActivity())
                                .getSharedPreferences("MyPrefs", getContext().MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedPreferences.edit();

                editor.putString("username", name);

                Toast.makeText(getContext(), name + " is saved!", Toast.LENGTH_SHORT).show();
                editor.apply();
            }else{
                Toast.makeText(getContext(), "Please enter your name", Toast.LENGTH_SHORT).show();
            }});


        binding.buttonDelete.setOnClickListener(v -> {
            String oldText = binding.editTextName.getText().toString();
            binding.editTextName.getText().clear();

            Snackbar snackbar = Snackbar.make(binding.getRoot(), "Text deleted", Snackbar.LENGTH_LONG);

            snackbar.setBackgroundTint(ContextCompat.getColor(
                    Objects.requireNonNull(getContext()), R.color.purple_500));

            snackbar.setTextColor(ContextCompat.getColor(
                    Objects.requireNonNull(getContext()), R.color.white));

            snackbar.setAction("Undo", btn -> binding.editTextName.setText(oldText));
            snackbar.setActionTextColor(ContextCompat.getColor(
                    Objects.requireNonNull(getContext()), R.color.teal_200));
            snackbar.show();
        });

        binding.buttonGetSavedName.setOnClickListener(v -> {
            SharedPreferences sharedPreferences = Objects.requireNonNull(getActivity())
                    .getSharedPreferences("MyPrefs", getContext().MODE_PRIVATE);
            String savedName = sharedPreferences.getString("username", null);

            if (savedName != null) {
                Toast.makeText(getContext(), "Saved name: " + savedName, Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(getContext(), "No name saved", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}

