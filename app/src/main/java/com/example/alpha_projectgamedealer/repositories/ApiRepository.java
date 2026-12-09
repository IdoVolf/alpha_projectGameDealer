package com.example.alpha_projectgamedealer.repositories;

import com.example.alpha_projectgamedealer.models.ApiData;

import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ApiRepository {

    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    public interface ApiCallback {
        void onSuccess(ApiData data);
        void onError(Exception e);
    }

    public void fetchData(ApiCallback callback) {

        executor.execute(() -> {

            try {
                URL url = new URL("https://api.open-meteo.com/v1/forecast?latitude=31.77&longitude=35.21&current=temperature_2m,relative_humidity_2m,wind_speed_10m&timezone=auto");

                HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                connection.setRequestMethod("GET");

                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(connection.getInputStream())
                );

                StringBuilder response = new StringBuilder();
                String line;

                while ((line = reader.readLine()) != null) {
                    response.append(line);
                }

                reader.close();
                connection.disconnect();

                JSONObject json = new JSONObject(response.toString());
                JSONObject current = json.getJSONObject("current");

                ApiData data = new ApiData(
                        current.getDouble("temperature_2m"),
                        current.getInt("relative_humidity_2m"),
                        current.getDouble("wind_speed_10m")
                );

                android.os.Handler mainHandler =
                        new android.os.Handler(android.os.Looper.getMainLooper());

                mainHandler.post(() -> callback.onSuccess(data));

            } catch (Exception e) {

                android.os.Handler mainHandler =
                        new android.os.Handler(android.os.Looper.getMainLooper());

                mainHandler.post(() -> callback.onError(e));
            }
        });
    }
}