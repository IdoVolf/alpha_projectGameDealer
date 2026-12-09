package com.example.alpha_projectgamedealer.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.alpha_projectgamedealer.R;
import com.example.alpha_projectgamedealer.viewmodels.GeminiViewModel;

public class Fragment5 extends Fragment {

    private GeminiViewModel viewModel;

    private TextView productName;
    private TextView productPrice;
    private TextView productCategory;
    private TextView statusText;

    public Fragment5() {
        // Required empty public constructor
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        return inflater.inflate(R.layout.fragment_5, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view,
                              @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        viewModel = new ViewModelProvider(this).get(GeminiViewModel.class);

        productName = view.findViewById(R.id.productName);
        productPrice = view.findViewById(R.id.productPrice);
        productCategory = view.findViewById(R.id.productCategory);
        statusText = view.findViewById(R.id.statusText);

        Button generateButton = view.findViewById(R.id.generateButton);

        generateButton.setOnClickListener(v -> {
            statusText.setText("Generating product...");
            viewModel.generateProduct();
        });

        viewModel.getProductData().observe(getViewLifecycleOwner(), product -> {
            if (product != null) {
                productName.setText("Name: " + product.getName());
                productPrice.setText("Price: " + product.getPrice());
                productCategory.setText("Category: " + product.getCategory());
                statusText.setText("Product generated successfully!");
            }
        });

        viewModel.getError().observe(getViewLifecycleOwner(), error -> {
            if (error != null) {
                statusText.setText("Error: " + error);
            }
        });
    }
}
