
package com.example.alpha_projectgamedealer.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.alpha_projectgamedealer.R;
import com.example.alpha_projectgamedealer.adapters.DataAdapter;
import com.example.alpha_projectgamedealer.viewmodels.DataViewModel;
import com.example.alpha_projectgamedealer.viewmodels.DataViewModelFactory;

public class Fragment3 extends Fragment {

    private DataViewModel dataViewModel;
    private DataAdapter adapter;

    public Fragment3() {
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_3, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view,
                              @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        EditText input = view.findViewById(R.id.dataInput);
        Button uploadButton = view.findViewById(R.id.uploadButton);
        RecyclerView recyclerView = view.findViewById(R.id.dataRecyclerView);

        if (input == null || uploadButton == null || recyclerView == null) {
            Toast.makeText(requireContext(),
                    "Fragment3 layout is missing a required view!",
                    Toast.LENGTH_LONG).show();
            return;
        }

        dataViewModel = new ViewModelProvider(
                this,
                new DataViewModelFactory()
        ).get(DataViewModel.class);

        adapter = new DataAdapter();

        recyclerView.setLayoutManager(
                new LinearLayoutManager(requireContext()));
        recyclerView.setAdapter(adapter);

        uploadButton.setOnClickListener(v -> {
            String text = input.getText().toString().trim();

            if (text.isEmpty()) {
                input.setError("Enter some text");
                return;
            }

            dataViewModel.uploadData(text);
            input.setText("");
        });

        dataViewModel.getItems().observe(getViewLifecycleOwner(),
                items -> adapter.setItems(items));

        dataViewModel.getStatus().observe(getViewLifecycleOwner(),
                status -> {
                    if (status != null) {
                        Toast.makeText(requireContext(),
                                status, Toast.LENGTH_SHORT).show();
                    }
                });

        dataViewModel.downloadData();
    }
}


