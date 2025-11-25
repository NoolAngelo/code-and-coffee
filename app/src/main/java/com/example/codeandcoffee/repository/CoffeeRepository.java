package com.example.codeandcoffee.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.codeandcoffee.R;
import com.example.codeandcoffee.model.CartItem;
import com.example.codeandcoffee.model.Coffee;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Repository for managing coffee data and cart items.
 * Acts as a single source of truth for the app's data.
 */
public class CoffeeRepository {
    
    private static CoffeeRepository instance;
    
    private final MutableLiveData<List<Coffee>> allCoffees = new MutableLiveData<>();
    private final MutableLiveData<List<CartItem>> cartItems = new MutableLiveData<>(new ArrayList<>());
    private final List<Coffee> coffeeDatabase;

    private CoffeeRepository() {
        coffeeDatabase = initializeCoffeeDatabase();
        allCoffees.setValue(new ArrayList<>(coffeeDatabase));
    }

    public static synchronized CoffeeRepository getInstance() {
        if (instance == null) {
            instance = new CoffeeRepository();
        }
        return instance;
    }

    private List<Coffee> initializeCoffeeDatabase() {
        List<Coffee> coffees = new ArrayList<>();
        
        coffees.add(new Coffee(
                "cappuccino",
                "Cappuccino",
                "Espresso, steamed whole milk, and thick foam—a perfect blend for a velvety, aromatic delight!",
                "Cappuccino",
                4.33,
                R.drawable.cappucino,
                4.5
        ));

        coffees.add(new Coffee(
                "cold_brew",
                "Cold Brew",
                "Smooth, bold coffee steeped cold for 12+ hours. Perfect for a refreshing caffeine boost!",
                "Cold Brew",
                4.50,
                R.drawable.coldbrew,
                4.7
        ));

        coffees.add(new Coffee(
                "latte_macchiato",
                "Latte Macchiato",
                "Creamy steamed milk marked with a shot of espresso. Mild, milky, and absolutely delicious!",
                "Latte",
                4.25,
                R.drawable.coffee_latte_machiato,
                4.3
        ));

        coffees.add(new Coffee(
                "hot_chocolate",
                "Hot Chocolate",
                "Rich, velvety chocolate made with premium cocoa and steamed milk. A warm hug in a cup!",
                "Other",
                3.99,
                R.drawable.hot_choco1,
                4.8
        ));

        coffees.add(new Coffee(
                "mocha",
                "Mocha",
                "The perfect marriage of espresso and chocolate, topped with whipped cream.",
                "Espresso",
                4.75,
                R.drawable.hot_choco2,
                4.6
        ));

        coffees.add(new Coffee(
                "americano",
                "Americano",
                "Bold espresso diluted with hot water. Simple, strong, and satisfying!",
                "Americano",
                3.50,
                R.drawable.americano_coffee,
                4.4
        ));

        return coffees;
    }

    // Coffee operations
    public LiveData<List<Coffee>> getAllCoffees() {
        return allCoffees;
    }

    public List<Coffee> getCoffeesByCategory(String category) {
        if (category == null || category.isEmpty()) {
            return new ArrayList<>(coffeeDatabase);
        }
        return coffeeDatabase.stream()
                .filter(coffee -> coffee.getCategory().equalsIgnoreCase(category))
                .collect(Collectors.toList());
    }

    public Coffee getCoffeeById(String id) {
        return coffeeDatabase.stream()
                .filter(coffee -> coffee.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public void filterCoffees(String category) {
        if (category == null || category.isEmpty()) {
            allCoffees.setValue(new ArrayList<>(coffeeDatabase));
        } else {
            allCoffees.setValue(getCoffeesByCategory(category));
        }
    }

    // Cart operations
    public LiveData<List<CartItem>> getCartItems() {
        return cartItems;
    }

    public void addToCart(CartItem item) {
        List<CartItem> currentCart = cartItems.getValue();
        if (currentCart == null) {
            currentCart = new ArrayList<>();
        }
        currentCart.add(item);
        cartItems.setValue(currentCart);
    }

    public void removeFromCart(CartItem item) {
        List<CartItem> currentCart = cartItems.getValue();
        if (currentCart != null) {
            currentCart.remove(item);
            cartItems.setValue(currentCart);
        }
    }

    public void clearCart() {
        cartItems.setValue(new ArrayList<>());
    }

    public double getCartTotal() {
        List<CartItem> currentCart = cartItems.getValue();
        if (currentCart == null || currentCart.isEmpty()) {
            return 0.0;
        }
        return currentCart.stream()
                .mapToDouble(CartItem::getTotalPrice)
                .sum();
    }

    public int getCartItemCount() {
        List<CartItem> currentCart = cartItems.getValue();
        if (currentCart == null) {
            return 0;
        }
        return currentCart.stream()
                .mapToInt(CartItem::getQuantity)
                .sum();
    }
}
