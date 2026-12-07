
package com.example.alpha_projectgamedealer.fragments.data;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;

public class LoginRepository {

    private FirebaseAuth auth;

    public LoginRepository() {
        auth = FirebaseAuth.getInstance();
    }

    public void login(String email, String password,
                      OnCompleteListener<AuthResult> callback) {

        auth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(callback);
    }

    public void register(String email, String password,
                         OnCompleteListener<AuthResult> callback) {

        auth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener(callback);
    }

    public void logout() {
        auth.signOut();
    }
}
