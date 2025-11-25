package com.example.codeandcoffee;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import android.os.Bundle;
import android.widget.Toast;

import com.example.codeandcoffee.databinding.ActivityCheckoutBinding;
import com.example.codeandcoffee.model.Coffee;
import com.example.codeandcoffee.viewmodel.CheckoutViewModel;

/**
 * Coffee product detail and checkout screen.
 * Allows users to select size, toppings, and add to cart.
 */
public class CappuccinoCheckoutActivity extends AppCompatActivity {
    
    public static final String EXTRA_COFFEE_ID = "extra_coffee_id";
    public static final String EXTRA_COFFEE_NAME = "extra_coffee_name";
    public static final String EXTRA_COFFEE_PRICE = "extra_coffee_price";
    public static final String EXTRA_COFFEE_IMAGE = "extra_coffee_image";
    
    private ActivityCheckoutBinding binding;
    private CheckoutViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityCheckoutBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setupViewModel();
        loadCoffeeFromIntent();
        setupClickListeners();
        observeData();
    }

    private void setupViewModel() {
        viewModel = new ViewModelProvider(this).get(CheckoutViewModel.class);
    }

    private void loadCoffeeFromIntent() {
        String coffeeId = getIntent().getStringExtra(EXTRA_COFFEE_ID);
        String coffeeName = getIntent().getStringExtra(EXTRA_COFFEE_NAME);
        double coffeePrice = getIntent().getDoubleExtra(EXTRA_COFFEE_PRICE, 4.33);
        int coffeeImage = getIntent().getIntExtra(EXTRA_COFFEE_IMAGE, R.drawable.cappucino);

        if (coffeeId != null) {
            viewModel.loadCoffee(coffeeId, coffeeName, coffeePrice, coffeeImage);
        } else {
            // Default to Cappuccino if no coffee specified
            viewModel.loadCoffee("cappuccino", "Cappuccino", 4.33, R.drawable.cappucino);
        }
    }

    private void setupClickListeners() {
        binding.btnback.setOnClickListener(v -> finish());
        
        binding.btnfavorite.setOnClickListener(v -> {
            viewModel.toggleFavorite();
            Toast.makeText(this, 
                    viewModel.isFavorite().getValue() ? 
                            R.string.added_to_favorites : R.string.removed_from_favorites, 
                    Toast.LENGTH_SHORT).show();
        });

        // Size selection buttons
        binding.btnSmall.setOnClickListener(v -> viewModel.selectSize(Coffee.Size.SMALL));
        binding.btnMedium.setOnClickListener(v -> viewModel.selectSize(Coffee.Size.MEDIUM));
        binding.btnLarge.setOnClickListener(v -> viewModel.selectSize(Coffee.Size.LARGE));
        binding.btnExtraLarge.setOnClickListener(v -> viewModel.selectSize(Coffee.Size.EXTRA_LARGE));

        // Topping selection buttons
        binding.btnAlmond.setOnClickListener(v -> viewModel.toggleTopping("Almond"));
        binding.btnCream.setOnClickListener(v -> viewModel.toggleTopping("Cream"));
        binding.btnNutmeg.setOnClickListener(v -> viewModel.toggleTopping("Nutmeg"));
        binding.btnChocolate.setOnClickListener(v -> viewModel.toggleTopping("Chocolate"));

        // Add to cart button
        binding.btnAddToCart.setOnClickListener(v -> {
            viewModel.addToCart();
            Toast.makeText(this, R.string.added_to_cart, Toast.LENGTH_SHORT).show();
        });
    }

    private void observeData() {
        viewModel.getCoffeeName().observe(this, name -> {
            binding.txtCoffeeName.setText(name);
        });

        viewModel.getCoffeeDescription().observe(this, description -> {
            binding.txtCoffeeDescription.setText(description);
        });

        viewModel.getCoffeeImage().observe(this, imageResId -> {
            binding.imageViewCoffee.setImageResource(imageResId);
        });

        viewModel.getTotalPrice().observe(this, price -> {
            binding.tvPrice.setText(getString(R.string.price_format, price));
        });

        viewModel.getSelectedSize().observe(this, size -> {
            updateSizeButtonStates(size);
        });

        viewModel.getRating().observe(this, rating -> {
            binding.btnRating.setText(getString(R.string.rating_format, rating));
        });
    }

    private void updateSizeButtonStates(Coffee.Size selectedSize) {
        int selectedColor = getColor(R.color.coffee_brown_primary);
        int unselectedColor = getColor(R.color.coffee_beige);
        int selectedTextColor = getColor(R.color.white);
        int unselectedTextColor = getColor(R.color.black);

        binding.btnSmall.setBackgroundTintList(
                android.content.res.ColorStateList.valueOf(
                        selectedSize == Coffee.Size.SMALL ? selectedColor : unselectedColor));
        binding.btnSmall.setTextColor(
                selectedSize == Coffee.Size.SMALL ? selectedTextColor : unselectedTextColor);

        binding.btnMedium.setBackgroundTintList(
                android.content.res.ColorStateList.valueOf(
                        selectedSize == Coffee.Size.MEDIUM ? selectedColor : unselectedColor));
        binding.btnMedium.setTextColor(
                selectedSize == Coffee.Size.MEDIUM ? selectedTextColor : unselectedTextColor);

        binding.btnLarge.setBackgroundTintList(
                android.content.res.ColorStateList.valueOf(
                        selectedSize == Coffee.Size.LARGE ? selectedColor : unselectedColor));
        binding.btnLarge.setTextColor(
                selectedSize == Coffee.Size.LARGE ? selectedTextColor : unselectedTextColor);

        binding.btnExtraLarge.setBackgroundTintList(
                android.content.res.ColorStateList.valueOf(
                        selectedSize == Coffee.Size.EXTRA_LARGE ? selectedColor : unselectedColor));
        binding.btnExtraLarge.setTextColor(
                selectedSize == Coffee.Size.EXTRA_LARGE ? selectedTextColor : unselectedTextColor);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        binding = null;
    }
}
