
package com.example.alpha_projectgamedealer.viewmodels;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.alpha_projectgamedealer.repositories.NotificationRepository;

public class NotificationViewModel extends ViewModel {

    private final NotificationRepository repository;

    private final MutableLiveData<Boolean> alarmScheduled = new MutableLiveData<>();

    public NotificationViewModel(NotificationRepository repository) {
        this.repository = repository;
    }

    public LiveData<Boolean> getAlarmScheduled() {
        return alarmScheduled;
    }

    public void scheduleTestAlarm(long delayMillis, int notificationId) {

        String title = "Test Notification";
        String message = "Your scheduled notification has arrived!";

        boolean success = repository.scheduleTestAlarm(
                delayMillis,
                notificationId,
                title,
                message
        );

        alarmScheduled.setValue(success);
    }
}
