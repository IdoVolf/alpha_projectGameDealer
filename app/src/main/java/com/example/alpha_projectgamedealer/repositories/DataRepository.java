
package com.example.alpha_projectgamedealer.repositories;

import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.HashMap;
import java.util.Map;

public class DataRepository {

    private final FirebaseFirestore db;
    private final FirebaseAuth auth;

    public DataRepository() {
        db = FirebaseFirestore.getInstance();
        auth = FirebaseAuth.getInstance();
    }

    private String getUserId() {
        FirebaseUser user = auth.getCurrentUser();

        if (user == null) {
            throw new IllegalStateException("You must be logged in first.");
        }

        return user.getUid();
    }

    public Task<DocumentReference> uploadData(String text) {
        try {
            String userId = getUserId();

            Map<String, Object> data = new HashMap<>();
            data.put("text", text);

            return db.collection("users")
                    .document(userId)
                    .collection("strings")
                    .add(data);

        } catch (Exception e) {
            return Tasks.forException(e);
        }
    }

    public Task<QuerySnapshot> downloadData() {
        try {
            String userId = getUserId();

            return db.collection("users")
                    .document(userId)
                    .collection("strings")
                    .get();

        } catch (Exception e) {
            return Tasks.forException(e);
        }
    }
}
