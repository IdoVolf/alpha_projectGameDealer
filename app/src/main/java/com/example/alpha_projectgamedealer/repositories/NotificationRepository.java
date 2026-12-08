
package com.example.alpha_projectgamedealer.repositories;

import android.content.Context;

import com.example.alpha_projectgamedealer.notifications.AlarmScheduler;

public class NotificationRepository {

    private final Context context;

    public NotificationRepository(Context context) {
        this.context = context.getApplicationContext();
    }

    public boolean scheduleTestAlarm(
            long delayMillis,
            int notificationId,
            String title,
            String message) {

        return AlarmScheduler.scheduleAlarm(
                context,
                delayMillis,
                notificationId,
                title,
                message
        );
    }
}
