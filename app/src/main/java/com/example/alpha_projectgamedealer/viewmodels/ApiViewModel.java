package com.example.alpha_projectgamedealer.viewmodels;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.alpha_projectgamedealer.models.ApiData;
import com.example.alpha_projectgamedealer.repositories.ApiRepository;

public class ApiViewModel extends ViewModel {

    private final ApiRepository repository = new ApiRepository();

    private final MutableLiveData<ApiData> apiData = new MutableLiveData<>();
    private final MutableLiveData<String> error = new MutableLiveData<>();

    public MutableLiveData<ApiData> getApiData() {
        return apiData;
    }

    public MutableLiveData<String> getError() {
        return error;
    }

    public void fetchData() {

        repository.fetchData(new ApiRepository.ApiCallback() {

            @Override
            public void onSuccess(ApiData data) {
                apiData.setValue(data);
            }

            @Override
            public void onError(Exception e) {
                error.setValue(e.getMessage());
            }
        });
    }
}