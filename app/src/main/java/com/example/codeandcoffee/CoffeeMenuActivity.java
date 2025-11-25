package com.example.codeandcoffee;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import android.content.Intent;
import android.os.Bundle;

import com.example.codeandcoffee.adapter.CoffeeAdapter;
import com.example.codeandcoffee.databinding.ActivityCoffeeMenuBinding;
import com.example.codeandcoffee.viewmodel.CoffeeMenuViewModel;

/**
 * Coffee menu screen displaying available coffee options.
 * Users can browse popular coffees and navigate to checkout or profile.
 */
public class CoffeeMenuActivity extends AppCompatActivity {
    private ActivityCoffeeMenuBinding binding;
    private CoffeeMenuViewModel viewModel;
    private CoffeeAdapter coffeeAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityCoffeeMenuBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setupViewModel();
        setupRecyclerView();
        setupClickListeners();
        observeData();
    }

    private void setupViewModel() {
        viewModel = new ViewModelProvider(this).get(CoffeeMenuViewModel.class);
    }

    private void setupRecyclerView() {
        coffeeAdapter = new CoffeeAdapter(coffee -> {
            // Navigate to checkout with selected coffee
            Intent intent = new Intent(this, CappuccinoCheckoutActivity.class);
            intent.putExtra(CappuccinoCheckoutActivity.EXTRA_COFFEE_ID, coffee.getId());
            intent.putExtra(CappuccinoCheckoutActivity.EXTRA_COFFEE_NAME, coffee.getName());
            intent.putExtra(CappuccinoCheckoutActivity.EXTRA_COFFEE_PRICE, coffee.getBasePrice());
            intent.putExtra(CappuccinoCheckoutActivity.EXTRA_COFFEE_IMAGE, coffee.getImageResId());
            startActivity(intent);
        });

        binding.recyclerViewCoffee.setLayoutManager(
                new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        binding.recyclerViewCoffee.setAdapter(coffeeAdapter);
    }

    private void setupClickListeners() {
        // Navigate back to home - use finish() to avoid creating duplicate activities
        binding.btnToHome.setOnClickListener(v -> finish());

        // Navigate to profile
        binding.btnProfile.setOnClickListener(v -> {
            Intent intent = new Intent(this, ProfileActivity.class);
            startActivity(intent);
        });

        // Category filter buttons
        binding.btnColdBrew.setOnClickListener(v -> viewModel.filterByCategory("Cold Brew"));
        binding.btnEspresso.setOnClickListener(v -> viewModel.filterByCategory("Espresso"));
        binding.btnCappuccino.setOnClickListener(v -> viewModel.filterByCategory("Cappuccino"));
        binding.btnLatte.setOnClickListener(v -> viewModel.filterByCategory("Latte"));
        binding.btnAmericano.setOnClickListener(v -> viewModel.filterByCategory("Americano"));

        // See all button
        binding.tvSeeAll.setOnClickListener(v -> viewModel.clearFilter());
    }

    private void observeData() {
        viewModel.getCoffeeList().observe(this, coffees -> {
            coffeeAdapter.submitList(coffees);
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        binding = null;
    }
}
