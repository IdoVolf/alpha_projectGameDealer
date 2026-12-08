package com.example.alpha_projectgamedealer.viewmodels;

import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

import com.example.alpha_projectgamedealer.repositories.DataRepository;

public class DataViewModelFactory implements ViewModelProvider.Factory {

    @NonNull
    @Override
    @SuppressWarnings("unchecked")
    public <T extends ViewModel> T create(@NonNull Class<T> modelClass) {

        if (modelClass.isAssignableFrom(DataViewModel.class)) {
            return (T) new DataViewModel(new DataRepository());
        }

        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}