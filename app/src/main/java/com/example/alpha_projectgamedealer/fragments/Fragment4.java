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
import com.example.alpha_projectgamedealer.viewmodels.ApiViewModel;

public class Fragment4 extends Fragment {

    private ApiViewModel viewModel;

    private TextView temperatureText;
    private TextView humidityText;
    private TextView windText;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        return inflater.inflate(R.layout.fragment_4, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        temperatureText = view.findViewById(R.id.temperatureText);
        humidityText = view.findViewById(R.id.humidityText);
        windText = view.findViewById(R.id.windText);

        Button fetchButton = view.findViewById(R.id.fetchButton);

        viewModel = new ViewModelProvider(this).get(ApiViewModel.class);

        viewModel.getApiData().observe(getViewLifecycleOwner(), data -> {
            temperatureText.setText("Temperature: " + data.getTemperature() + "°C");
            humidityText.setText("Humidity: " + data.getHumidity() + "%");
            windText.setText("Wind: " + data.getWindSpeed() + " km/h");
        });

        viewModel.getError().observe(getViewLifecycleOwner(), error -> {
            if (error != null) {
                temperatureText.setText("Error: " + error);
            }
        });

        fetchButton.setOnClickListener(v -> viewModel.fetchData());
    }
}
