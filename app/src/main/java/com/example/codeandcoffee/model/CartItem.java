package com.example.codeandcoffee.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * Data model representing an item in the shopping cart.
 */
public class CartItem {
    private final String id;
    private final Coffee coffee;
    private final Coffee.Size size;
    private final List<String> toppings;
    private int quantity;

    public CartItem(Coffee coffee, Coffee.Size size, List<String> toppings) {
        this.id = UUID.randomUUID().toString();
        this.coffee = coffee;
        this.size = size;
        this.toppings = new ArrayList<>(toppings);
        this.quantity = 1;
    }

    // Getters
    public String getId() { return id; }
    public Coffee getCoffee() { return coffee; }
    public Coffee.Size getSize() { return size; }
    public List<String> getToppings() { return new ArrayList<>(toppings); }
    public int getQuantity() { return quantity; }

    // Setters
    public void setQuantity(int quantity) {
        this.quantity = Math.max(1, quantity);
    }

    public void incrementQuantity() {
        quantity++;
    }

    public void decrementQuantity() {
        if (quantity > 1) {
            quantity--;
        }
    }

    /**
     * Calculate total price for this cart item.
     * Includes base price for size plus topping charges.
     */
    public double getTotalPrice() {
        double basePrice = coffee.getPriceForSize(size);
        double toppingPrice = toppings.size() * 0.50; // $0.50 per topping
        return (basePrice + toppingPrice) * quantity;
    }

    /**
     * Get a formatted description of the item.
     */
    public String getFormattedDescription() {
        StringBuilder sb = new StringBuilder();
        sb.append(size.getDisplayName()).append(" ").append(coffee.getName());
        if (!toppings.isEmpty()) {
            sb.append(" with ").append(String.join(", ", toppings));
        }
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CartItem cartItem = (CartItem) o;
        return Objects.equals(id, cartItem.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
