
package com.example.alpha_projectgamedealer.viewmodels;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

import com.example.alpha_projectgamedealer.repositories.NotificationRepository;

public class NotificationViewModelFactory implements ViewModelProvider.Factory {

    private final Context context;

    public NotificationViewModelFactory(Context context) {
        this.context = context.getApplicationContext();
    }

    @NonNull
    @Override
    @SuppressWarnings("unchecked")
    public <T extends ViewModel> T create(@NonNull Class<T> modelClass) {

        if (modelClass.isAssignableFrom(NotificationViewModel.class)) {
            return (T) new NotificationViewModel(
                    new NotificationRepository(context)
            );
        }

        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
