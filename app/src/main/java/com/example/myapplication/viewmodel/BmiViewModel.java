package com.example.myapplication.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.example.myapplication.models.BmiRecord;
import com.example.myapplication.repository.BmiRepository;

import java.util.List;

public class BmiViewModel extends AndroidViewModel {
    private BmiRepository repository;
    private LiveData<List<BmiRecord>> allRecords;

    public BmiViewModel(@NonNull Application application) {
        super(application);
        repository = new BmiRepository(application);
        allRecords = repository.getAllRecords();
    }

    public void insert(BmiRecord record) {
        repository.insert(record);
    }

    public void delete(BmiRecord record) {
        repository.delete(record);
    }

    public void deleteAll() {
        repository.deleteAll();
    }

    public LiveData<List<BmiRecord>> getAllRecords() {
        return allRecords;
    }
}
