package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.example.myapplication.activities.SplashActivity;
import com.example.myapplication.databinding.ActivityMainBinding;
import com.example.myapplication.fragments.ResultBottomSheet;
import com.example.myapplication.fragments.WaterBottomSheet;
import com.example.myapplication.models.BmiRecord;
import com.example.myapplication.utils.HealthUtils;
import com.example.myapplication.viewmodel.BmiViewModel;
import com.example.myapplication.activities.HistoryActivity;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private BmiViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.toolbar);

        viewModel = new ViewModelProvider(this).get(BmiViewModel.class);

        binding.tvHealthTip.setText(HealthUtils.getRandomTip());
        binding.btnCalculate.setOnClickListener(v -> calculateBmi());
        
        binding.cardWater.setOnClickListener(v -> showWaterIntake());
    }

    private void showWaterIntake() {
        String weightStr = binding.etWeight.getText().toString();
        if (weightStr.isEmpty()) {
            Toast.makeText(this, "Please enter weight first", Toast.LENGTH_SHORT).show();
            return;
        }
        double weight = Double.parseDouble(weightStr);
        WaterBottomSheet bottomSheet = WaterBottomSheet.newInstance(weight);
        bottomSheet.show(getSupportFragmentManager(), "WaterBottomSheet");
    }

    private void calculateBmi() {
        String heightStr = binding.etHeight.getText().toString();
        String weightStr = binding.etWeight.getText().toString();
        String ageStr = binding.etAge.getText().toString();

        if (heightStr.isEmpty() || weightStr.isEmpty() || ageStr.isEmpty()) {
            Toast.makeText(this, R.string.error_empty_fields, Toast.LENGTH_SHORT).show();
            return;
        }

        double height = Double.parseDouble(heightStr);
        double weight = Double.parseDouble(weightStr);
        int age = Integer.parseInt(ageStr);

        if (height < 80 || height > 250) {
            binding.heightLayout.setError(getString(R.string.error_invalid_height));
            return;
        } else {
            binding.heightLayout.setError(null);
        }

        if (weight < 20 || weight > 300) {
            binding.weightLayout.setError(getString(R.string.error_invalid_weight));
            return;
        } else {
            binding.weightLayout.setError(null);
        }

        if (age < 2 || age > 120) {
            binding.ageLayout.setError(getString(R.string.error_invalid_age));
            return;
        } else {
            binding.ageLayout.setError(null);
        }

        double heightInMeter = height / 100;
        double bmiValue = weight / (heightInMeter * heightInMeter);
        String category = getBmiCategory(bmiValue);
        String gender = binding.radioMale.isChecked() ? getString(R.string.male) : getString(R.string.female);

        BmiRecord record = new BmiRecord(bmiValue, category, height, weight, age, gender, System.currentTimeMillis());
        viewModel.insert(record);

        showResult(bmiValue, category, height);
    }

    private String getBmiCategory(double bmi) {
        if (bmi < 18.5) return getString(R.string.underweight);
        else if (bmi < 25) return getString(R.string.normal);
        else if (bmi < 30) return getString(R.string.overweight);
        else return getString(R.string.obese);
    }

    private void showResult(double bmi, String category, double height) {
        ResultBottomSheet bottomSheet = ResultBottomSheet.newInstance(bmi, category, height);
        bottomSheet.show(getSupportFragmentManager(), "ResultBottomSheet");
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.action_history) {
            startActivity(new Intent(this, HistoryActivity.class));
            return true;
        } else if (item.getItemId() == R.id.action_settings) {
            // Navigate to Settings
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
