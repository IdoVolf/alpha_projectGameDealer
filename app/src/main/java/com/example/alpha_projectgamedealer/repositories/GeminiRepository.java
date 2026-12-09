
package com.example.alpha_projectgamedealer.repositories;

import android.os.Handler;
import android.os.Looper;


import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;

import com.google.firebase.ai.FirebaseAI;
import com.google.firebase.ai.GenerativeModel;
import com.google.firebase.ai.java.GenerativeModelFutures;
import com.google.firebase.ai.type.Content;
import com.google.firebase.ai.type.GenerateContentResponse;
import com.google.firebase.ai.type.GenerationConfig;
import com.google.firebase.ai.type.GenerativeBackend;
import com.google.firebase.ai.type.Schema;
import com.example.alpha_projectgamedealer.models.ProductData;
import org.json.JSONObject;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;

public class GeminiRepository {

    private final GenerativeModelFutures model;

    private final Executor mainExecutor =
            command -> new Handler(Looper.getMainLooper()).post(command);

    public interface GeminiCallback {
        void onSuccess(ProductData product);
        void onError(Throwable error);
    }

    public GeminiRepository() {

        Map<String, Schema> properties = new HashMap<>();

        properties.put("name", Schema.str());
        properties.put("price", Schema.numInt());
        properties.put("category", Schema.str());

        Schema productSchema = Schema.obj(
                properties,
                Collections.emptyList()
        );

        GenerationConfig.Builder configBuilder =
                new GenerationConfig.Builder();

        configBuilder.responseMimeType = "application/json";
        configBuilder.responseSchema = productSchema;

        GenerationConfig config = configBuilder.build();

        GenerativeModel generativeModel =
                FirebaseAI.getInstance(GenerativeBackend.googleAI())
                        .generativeModel("gemini-4-hydrogen", config);

        model = GenerativeModelFutures.from(generativeModel);
    }

    public void generateProduct(GeminiCallback callback) {

        String prompt =
                "Generate information about one fictional computer mouse. " +
                        "Return its name, price in USD, and product category.";

        Content content = new Content.Builder()
                .addText(prompt)
                .build();

        ListenableFuture<GenerateContentResponse> response =
                model.generateContent(content);

        Futures.addCallback(response, new FutureCallback<GenerateContentResponse>() {

            @Override
            public void onSuccess(GenerateContentResponse result) {

                try {
                    String json = result.getText();

                    JSONObject object = new JSONObject(json);

                    ProductData product = new ProductData(
                            object.getString("name"),
                            object.getDouble("price"),
                            object.getString("category")
                    );

                    callback.onSuccess(product);

                } catch (Exception e) {
                    callback.onError(e);
                }
            }

            @Override
            public void onFailure(Throwable t) {
                callback.onError(t);
            }

        }, mainExecutor);
    }
}
