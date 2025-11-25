package com.example.codeandcoffee.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.codeandcoffee.R;
import com.example.codeandcoffee.model.CartItem;
import com.example.codeandcoffee.model.Coffee;
import com.example.codeandcoffee.repository.CoffeeRepository;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * ViewModel for the Checkout screen.
 * Manages coffee selection, size, toppings, and cart operations.
 */
public class CheckoutViewModel extends ViewModel {
    
    private final CoffeeRepository repository;
    
    private final MutableLiveData<String> coffeeId = new MutableLiveData<>();
    private final MutableLiveData<String> coffeeName = new MutableLiveData<>();
    private final MutableLiveData<String> coffeeDescription = new MutableLiveData<>();
    private final MutableLiveData<Integer> coffeeImage = new MutableLiveData<>();
    private final MutableLiveData<Double> basePrice = new MutableLiveData<>();
    private final MutableLiveData<Double> totalPrice = new MutableLiveData<>();
    private final MutableLiveData<Double> rating = new MutableLiveData<>(4.5);
    private final MutableLiveData<Coffee.Size> selectedSize = new MutableLiveData<>(Coffee.Size.LARGE);
    private final MutableLiveData<Boolean> isFavorite = new MutableLiveData<>(false);
    private final Set<String> selectedToppings = new HashSet<>();

    public CheckoutViewModel() {
        repository = CoffeeRepository.getInstance();
    }

    public void loadCoffee(String id, String name, double price, int imageResId) {
        coffeeId.setValue(id);
        coffeeName.setValue(name);
        basePrice.setValue(price);
        coffeeImage.setValue(imageResId);
        
        // Try to get full coffee details from repository
        Coffee coffee = repository.getCoffeeById(id);
        if (coffee != null) {
            coffeeDescription.setValue(coffee.getDescription());
            rating.setValue(coffee.getRating());
            isFavorite.setValue(coffee.isFavorite());
        } else {
            coffeeDescription.setValue("A delicious coffee beverage crafted with care.");
        }
        
        calculateTotalPrice();
    }

    // LiveData Getters
    public LiveData<String> getCoffeeName() { return coffeeName; }
    public LiveData<String> getCoffeeDescription() { return coffeeDescription; }
    public LiveData<Integer> getCoffeeImage() { return coffeeImage; }
    public LiveData<Double> getTotalPrice() { return totalPrice; }
    public LiveData<Double> getRating() { return rating; }
    public LiveData<Coffee.Size> getSelectedSize() { return selectedSize; }
    public LiveData<Boolean> isFavorite() { return isFavorite; }

    public void selectSize(Coffee.Size size) {
        selectedSize.setValue(size);
        calculateTotalPrice();
    }

    public void toggleTopping(String topping) {
        if (selectedToppings.contains(topping)) {
            selectedToppings.remove(topping);
        } else {
            selectedToppings.add(topping);
        }
        calculateTotalPrice();
    }

    public boolean isToppingSelected(String topping) {
        return selectedToppings.contains(topping);
    }

    public void toggleFavorite() {
        Boolean current = isFavorite.getValue();
        isFavorite.setValue(current == null || !current);
        
        // Update in repository
        Coffee coffee = repository.getCoffeeById(coffeeId.getValue());
        if (coffee != null) {
            coffee.setFavorite(Boolean.TRUE.equals(isFavorite.getValue()));
        }
    }

    private void calculateTotalPrice() {
        Double base = basePrice.getValue();
        Coffee.Size size = selectedSize.getValue();
        
        if (base == null) base = 4.33;
        if (size == null) size = Coffee.Size.LARGE;
        
        double sizeMultiplier;
        switch (size) {
            case SMALL:
                sizeMultiplier = -1.00;
                break;
            case MEDIUM:
                sizeMultiplier = -0.50;
                break;
            case EXTRA_LARGE:
                sizeMultiplier = 0.50;
                break;
            case LARGE:
            default:
                sizeMultiplier = 0;
                break;
        }
        
        double toppingPrice = selectedToppings.size() * 0.50;
        double total = base + sizeMultiplier + toppingPrice;
        
        totalPrice.setValue(Math.round(total * 100.0) / 100.0);
    }

    public void addToCart() {
        String id = coffeeId.getValue();
        Coffee coffee = repository.getCoffeeById(id);
        
        if (coffee == null) {
            // Create a temporary coffee object if not found
            coffee = new Coffee(
                    id != null ? id : "unknown",
                    coffeeName.getValue() != null ? coffeeName.getValue() : "Coffee",
                    coffeeDescription.getValue() != null ? coffeeDescription.getValue() : "",
                    "Other",
                    basePrice.getValue() != null ? basePrice.getValue() : 4.33,
                    coffeeImage.getValue() != null ? coffeeImage.getValue() : R.drawable.cappucino,
                    rating.getValue() != null ? rating.getValue() : 4.5
            );
        }
        
        CartItem cartItem = new CartItem(
                coffee,
                selectedSize.getValue() != null ? selectedSize.getValue() : Coffee.Size.LARGE,
                new ArrayList<>(selectedToppings)
        );
        
        repository.addToCart(cartItem);
    }
}
