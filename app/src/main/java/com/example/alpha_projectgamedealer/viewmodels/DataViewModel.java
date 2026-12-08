
package com.example.alpha_projectgamedealer.viewmodels;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.alpha_projectgamedealer.models.DataItem;
import com.example.alpha_projectgamedealer.repositories.DataRepository;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;
import java.util.List;

public class DataViewModel extends ViewModel {

    private final DataRepository repository;

    private final MutableLiveData<List<DataItem>> items = new MutableLiveData<>(new ArrayList<>());
    private final MutableLiveData<String> status = new MutableLiveData<>();

    public DataViewModel(DataRepository repository) {
        this.repository = repository;
    }

    public LiveData<List<DataItem>> getItems() {
        return items;
    }

    public LiveData<String> getStatus() {
        return status;
    }

    public void uploadData(String text) {
        repository.uploadData(text)
                .addOnSuccessListener(documentReference -> {
                    status.setValue("Upload successful!");
                    downloadData();
                })
                .addOnFailureListener(e ->
                        status.setValue("Upload failed: " + e.getMessage()));
    }

    public void downloadData() {
        repository.downloadData()
                .addOnSuccessListener(querySnapshot -> {
                    List<DataItem> dataList = new ArrayList<>();

                    for (var document : querySnapshot.getDocuments()) {
                        DataItem item = document.toObject(DataItem.class);

                        if (item != null) {
                            item.setId(document.getId());
                            dataList.add(item);
                        }
                    }

                    items.setValue(dataList);
                })
                .addOnFailureListener(e ->
                        status.setValue("Download failed: " + e.getMessage()));
    }
}
