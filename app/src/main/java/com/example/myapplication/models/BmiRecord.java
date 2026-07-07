package com.example.myapplication.models;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "bmi_history")
public class BmiRecord {
    @PrimaryKey(autoGenerate = true)
    private int id;
    
    private double bmiValue;
    private String category;
    private double height;
    private double weight;
    private int age;
    private String gender;
    private long timestamp;

    public BmiRecord(double bmiValue, String category, double height, double weight, int age, String gender, long timestamp) {
        this.bmiValue = bmiValue;
        this.category = category;
        this.height = height;
        this.weight = weight;
        this.age = age;
        this.gender = gender;
        this.timestamp = timestamp;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public double getBmiValue() { return bmiValue; }
    public String getCategory() { return category; }
    public double getHeight() { return height; }
    public double getWeight() { return weight; }
    public int getAge() { return age; }
    public String getGender() { return gender; }
    public long getTimestamp() { return timestamp; }
}
