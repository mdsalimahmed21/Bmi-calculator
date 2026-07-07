package com.example.myapplication.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.myapplication.databinding.BottomSheetWaterBinding;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;

import java.util.Locale;

public class WaterBottomSheet extends BottomSheetDialogFragment {

    private BottomSheetWaterBinding binding;
    private double weight;

    public static WaterBottomSheet newInstance(double weight) {
        WaterBottomSheet fragment = new WaterBottomSheet();
        Bundle args = new Bundle();
        args.putDouble("weight", weight);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            weight = getArguments().getDouble("weight");
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = BottomSheetWaterBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Simple formula: weight (kg) * 0.033
        double intake = weight * 0.033;
        binding.tvWaterResult.setText(String.format(Locale.getDefault(), "%.1f Liters", intake));

        binding.btnClose.setOnClickListener(v -> dismiss());
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
