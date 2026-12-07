
package com.example.alpha_projectgamedealer.fragments.ui.login;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import android.util.Patterns;

import com.example.alpha_projectgamedealer.fragments.data.LoginRepository;
import com.example.alpha_projectgamedealer.R;

public class LoginViewModel extends ViewModel {

    private final LoginRepository loginRepository;

    private final MutableLiveData<LoginFormState> loginFormState =
            new MutableLiveData<>(new LoginFormState(false));
    private final MutableLiveData<Boolean> authSuccess =
            new MutableLiveData<>();

    private final MutableLiveData<String> authError =
            new MutableLiveData<>();

    public LoginViewModel(LoginRepository loginRepository) {
        this.loginRepository = loginRepository;
    }

    public LiveData<LoginFormState> getLoginFormState() {
        return loginFormState;
    }

    public LiveData<Boolean> getAuthSuccess() {
        return authSuccess;
    }

    public LiveData<String> getAuthError() {
        return authError;
    }

    public void login(String email, String password) {
        authSuccess.setValue(false);
        authError.setValue(null);

        loginRepository.login(email, password, task -> {
            if (task.isSuccessful()) {
                authSuccess.setValue(true);
            } else {
                authError.setValue(task.getException() != null
                        ? task.getException().getMessage()
                        : "Login failed");
            }
        });
    }

    public void register(String email, String password) {
        authSuccess.setValue(false);
        authError.setValue(null);

        loginRepository.register(email, password, task -> {
            if (task.isSuccessful()) {
                authSuccess.setValue(true);
            } else {
                authError.setValue(task.getException() != null
                        ? task.getException().getMessage()
                        : "Registration failed");
            }
        });
    }

    public void loginDataChanged(String email, String password) {
        if (!isEmailValid(email)) {
            loginFormState.setValue(
                    new LoginFormState(R.string.invalid_username, null));
        } else if (!isPasswordValid(password)) {
            loginFormState.setValue(
                    new LoginFormState(null, R.string.invalid_password));
        } else {
            loginFormState.setValue(new LoginFormState(true));
        }
    }

    private boolean isEmailValid(String email) {
        return email != null &&
                Patterns.EMAIL_ADDRESS.matcher(email).matches();
    }

    private boolean isPasswordValid(String password) {
        return password != null && password.length() >= 6;
    }
}
