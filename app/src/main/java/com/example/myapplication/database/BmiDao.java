package com.example.myapplication.database;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import com.example.myapplication.models.BmiRecord;

import java.util.List;

@Dao
public interface BmiDao {
    @Insert
    void insert(BmiRecord record);

    @Delete
    void delete(BmiRecord record);

    @Query("SELECT * FROM bmi_history ORDER BY timestamp DESC")
    LiveData<List<BmiRecord>> getAllRecords();

    @Query("DELETE FROM bmi_history")
    void deleteAll();
}
