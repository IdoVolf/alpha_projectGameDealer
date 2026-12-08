package com.example.alpha_projectgamedealer.notifications;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

public class AlarmReceiver extends BroadcastReceiver {

    public static final String EXTRA_TITLE = "notification_title";
    public static final String EXTRA_MESSAGE = "notification_message";
    public static final String EXTRA_ID = "notification_id";

    @Override
    public void onReceive(Context context, Intent intent) {
        String rawTitle = intent.getStringExtra(EXTRA_TITLE);
        String rawMessage = intent.getStringExtra(EXTRA_MESSAGE);
        int notificationId = intent.getIntExtra(EXTRA_ID, 0);

        String title = (rawTitle != null) ? rawTitle : "Test Notification";
        String message = (rawMessage != null) ? rawMessage : "Your scheduled notification has arrived!";

        NotificationHelper.showNotification(context, title, message, notificationId);
    }
}
