package com.example.myapplication.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;

import com.example.myapplication.R;
import com.example.myapplication.databinding.BottomSheetResultBinding;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;

import java.util.Locale;

public class ResultBottomSheet extends BottomSheetDialogFragment {

    private BottomSheetResultBinding binding;
    private double bmi;
    private String category;
    private double height;

    public static ResultBottomSheet newInstance(double bmi, String category, double height) {
        ResultBottomSheet fragment = new ResultBottomSheet();
        Bundle args = new Bundle();
        args.putDouble("bmi", bmi);
        args.putString("category", category);
        args.putDouble("height", height);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            bmi = getArguments().getDouble("bmi");
            category = getArguments().getString("category");
            height = getArguments().getDouble("height");
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = BottomSheetResultBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        binding.tvBmiValue.setText(String.format(Locale.getDefault(), "%.1f", bmi));
        binding.tvBmiCategory.setText(category);

        int colorId = getCategoryColor(category);
        binding.tvBmiValue.setTextColor(ContextCompat.getColor(requireContext(), colorId));
        binding.tvBmiCategory.setTextColor(ContextCompat.getColor(requireContext(), colorId));

        calculateHealthyWeight();

        binding.btnShare.setOnClickListener(v -> shareResult());
    }

    private int getCategoryColor(String category) {
        if (category.equals(getString(R.string.underweight))) return R.color.underweight;
        if (category.equals(getString(R.string.normal))) return R.color.normal;
        if (category.equals(getString(R.string.overweight))) return R.color.overweight;
        return R.color.obese;
    }

    private void calculateHealthyWeight() {
        double heightInMeter = height / 100;
        double minWeight = 18.5 * (heightInMeter * heightInMeter);
        double maxWeight = 24.9 * (heightInMeter * heightInMeter);
        binding.tvHealthyWeight.setText(String.format(Locale.getDefault(), "%.1f kg - %.1f kg", minWeight, maxWeight));
    }

    private void shareResult() {
        String shareText = String.format(Locale.getDefault(), "My BMI is %.1f (%s). Calculated with Smart BMI Calculator.", bmi, category);
        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.setType("text/plain");
        intent.putExtra(Intent.EXTRA_TEXT, shareText);
        startActivity(Intent.createChooser(intent, "Share Result"));
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
