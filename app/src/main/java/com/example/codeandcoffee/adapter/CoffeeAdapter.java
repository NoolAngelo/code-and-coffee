package com.example.codeandcoffee.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

import com.example.codeandcoffee.databinding.ItemCoffeeBinding;
import com.example.codeandcoffee.model.Coffee;

/**
 * RecyclerView adapter for displaying coffee items.
 * Uses ListAdapter with DiffUtil for efficient updates.
 */
public class CoffeeAdapter extends ListAdapter<Coffee, CoffeeAdapter.CoffeeViewHolder> {

    private final OnCoffeeClickListener listener;

    public interface OnCoffeeClickListener {
        void onCoffeeClick(Coffee coffee);
    }

    public CoffeeAdapter(OnCoffeeClickListener listener) {
        super(DIFF_CALLBACK);
        this.listener = listener;
    }

    private static final DiffUtil.ItemCallback<Coffee> DIFF_CALLBACK = 
            new DiffUtil.ItemCallback<Coffee>() {
        @Override
        public boolean areItemsTheSame(@NonNull Coffee oldItem, @NonNull Coffee newItem) {
            return oldItem.getId().equals(newItem.getId());
        }

        @Override
        public boolean areContentsTheSame(@NonNull Coffee oldItem, @NonNull Coffee newItem) {
            return oldItem.equals(newItem) && 
                   oldItem.isFavorite() == newItem.isFavorite();
        }
    };

    @NonNull
    @Override
    public CoffeeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemCoffeeBinding binding = ItemCoffeeBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new CoffeeViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull CoffeeViewHolder holder, int position) {
        holder.bind(getItem(position), listener);
    }

    static class CoffeeViewHolder extends RecyclerView.ViewHolder {
        private final ItemCoffeeBinding binding;

        CoffeeViewHolder(ItemCoffeeBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        void bind(Coffee coffee, OnCoffeeClickListener listener) {
            binding.imgCoffee.setImageResource(coffee.getImageResId());
            binding.tvCoffeeName.setText(coffee.getName());
            binding.tvCoffeePrice.setText(String.format("$%.2f", coffee.getBasePrice()));
            binding.tvRating.setText(String.format("⭐ %.1f", coffee.getRating()));
            
            binding.imgCoffee.setContentDescription(coffee.getName());
            
            binding.getRoot().setOnClickListener(v -> {
                if (listener != null) {
                    listener.onCoffeeClick(coffee);
                }
            });
        }
    }
}
