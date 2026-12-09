
package com.example.alpha_projectgamedealer.viewmodels;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.alpha_projectgamedealer.models.ProductData;
import com.example.alpha_projectgamedealer.repositories.GeminiRepository;

public class GeminiViewModel extends ViewModel {

    private final GeminiRepository repository = new GeminiRepository();

    private final MutableLiveData<ProductData> productData = new MutableLiveData<>();
    private final MutableLiveData<String> error = new MutableLiveData<>();

    public MutableLiveData<ProductData> getProductData() {
        return productData;
    }

    public MutableLiveData<String> getError() {
        return error;
    }

    public void generateProduct() {

        repository.generateProduct(new GeminiRepository.GeminiCallback() {

            @Override
            public void onSuccess(ProductData product) {
                productData.setValue(product);
            }

            @Override
            public void onError(Throwable e) {
                error.setValue(e.getMessage());
            }
        });
    }
}

