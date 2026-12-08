
package com.example.alpha_projectgamedealer.fragments;

import android.Manifest;
import android.app.AlarmManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.alpha_projectgamedealer.R;
import com.example.alpha_projectgamedealer.viewmodels.NotificationViewModel;
import com.example.alpha_projectgamedealer.viewmodels.NotificationViewModelFactory;

public class Fragment2 extends Fragment {

    private NotificationViewModel notificationViewModel;

    private final ActivityResultLauncher<String> notificationPermissionLauncher =
            registerForActivityResult(
                    new ActivityResultContracts.RequestPermission(),
                    granted -> {
                        if (granted) {
                            Toast.makeText(requireContext(),
                                    "Permission granted! Press the button again.",
                                    Toast.LENGTH_SHORT).show();
                        } else {
                            Toast.makeText(requireContext(),
                                    "Notification permission denied.",
                                    Toast.LENGTH_SHORT).show();
                        }
                    }
            );

    public Fragment2() {
        // Required empty public constructor
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        return inflater.inflate(R.layout.fragment_2, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view,
                              @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        notificationViewModel = new ViewModelProvider(
                this,
                new NotificationViewModelFactory(requireContext())
        ).get(NotificationViewModel.class);

        Button test30SecondsButton =
                view.findViewById(R.id.test30SecondsButton);

        Button test1MinuteButton =
                view.findViewById(R.id.test1MinuteButton);

        notificationViewModel.getAlarmScheduled().observe(
                getViewLifecycleOwner(), success -> {

                    if (success == null) {
                        return;
                    }

                    String message = success
                            ? "Alarm scheduled successfully!"
                            : "Could not schedule alarm. Check exact alarm access.";

                    Toast.makeText(requireContext(),
                            message, Toast.LENGTH_SHORT).show();
                });

        test30SecondsButton.setOnClickListener(v ->
                scheduleTestAlarm(10_000, 30));

        test1MinuteButton.setOnClickListener(v ->
                scheduleTestAlarm(30_000, 60));
    }

    private void scheduleTestAlarm(long delayMillis, int notificationId) {

        // Check notification permission
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
                ContextCompat.checkSelfPermission(
                        requireContext(),
                        Manifest.permission.POST_NOTIFICATIONS
                ) != PackageManager.PERMISSION_GRANTED) {

            notificationPermissionLauncher.launch(
                    Manifest.permission.POST_NOTIFICATIONS);
            return;
        }

        // Check exact alarm permission
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {

            AlarmManager alarmManager =
                    (AlarmManager) requireContext().getSystemService(
                            Context.ALARM_SERVICE);

            if (!alarmManager.canScheduleExactAlarms()) {

                Intent intent = new Intent(
                        Settings.ACTION_REQUEST_SCHEDULE_EXACT_ALARM,
                        Uri.parse("package:" + requireContext().getPackageName())
                );

                startActivity(intent);
                return;
            }
        }

        notificationViewModel.scheduleTestAlarm(
                delayMillis,
                notificationId
        );
    }
}
