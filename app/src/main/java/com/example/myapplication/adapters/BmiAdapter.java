package com.example.myapplication.adapters;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.databinding.ItemBmiRecordBinding;
import com.example.myapplication.models.BmiRecord;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class BmiAdapter extends RecyclerView.Adapter<BmiAdapter.BmiViewHolder> {

    private List<BmiRecord> records = new ArrayList<>();
    private final SimpleDateFormat dateFormat = new SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault());

    @NonNull
    @Override
    public BmiViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemBmiRecordBinding binding = ItemBmiRecordBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new BmiViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull BmiViewHolder holder, int position) {
        BmiRecord record = records.get(position);
        holder.binding.tvBmi.setText(String.format(Locale.getDefault(), "%.1f", record.getBmiValue()));
        holder.binding.tvCategory.setText(record.getCategory());
        holder.binding.tvDate.setText(dateFormat.format(new Date(record.getTimestamp())));
        holder.binding.tvDetails.setText(String.format(Locale.getDefault(), "H: %.0f cm | W: %.1f kg", record.getHeight(), record.getWeight()));
    }

    @Override
    public int getItemCount() {
        return records.size();
    }

    public void setRecords(List<BmiRecord> records) {
        this.records = records;
        notifyDataSetChanged();
    }

    static class BmiViewHolder extends RecyclerView.ViewHolder {
        ItemBmiRecordBinding binding;

        BmiViewHolder(ItemBmiRecordBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
