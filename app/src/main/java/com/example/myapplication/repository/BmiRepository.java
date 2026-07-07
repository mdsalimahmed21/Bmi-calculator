package com.example.myapplication.repository;

import android.app.Application;

import androidx.lifecycle.LiveData;

import com.example.myapplication.database.AppDatabase;
import com.example.myapplication.database.BmiDao;
import com.example.myapplication.models.BmiRecord;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class BmiRepository {
    private BmiDao bmiDao;
    private LiveData<List<BmiRecord>> allRecords;
    private ExecutorService executorService;

    public BmiRepository(Application application) {
        AppDatabase database = AppDatabase.getInstance(application);
        bmiDao = database.bmiDao();
        allRecords = bmiDao.getAllRecords();
        executorService = Executors.newSingleThreadExecutor();
    }

    public void insert(BmiRecord record) {
        executorService.execute(() -> bmiDao.insert(record));
    }

    public void delete(BmiRecord record) {
        executorService.execute(() -> bmiDao.delete(record));
    }

    public void deleteAll() {
        executorService.execute(() -> bmiDao.deleteAll());
    }

    public LiveData<List<BmiRecord>> getAllRecords() {
        return allRecords;
    }
}
