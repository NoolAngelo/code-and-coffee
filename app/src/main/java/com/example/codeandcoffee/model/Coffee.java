package com.example.codeandcoffee.model;

import java.util.Objects;

/**
 * Data model representing a coffee product.
 */
public class Coffee {
    private final String id;
    private final String name;
    private final String description;
    private final String category;
    private final double basePrice;
    private final int imageResId;
    private final double rating;
    private boolean isFavorite;

    public Coffee(String id, String name, String description, String category, 
                  double basePrice, int imageResId, double rating) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.category = category;
        this.basePrice = basePrice;
        this.imageResId = imageResId;
        this.rating = rating;
        this.isFavorite = false;
    }

    // Getters
    public String getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public String getCategory() { return category; }
    public double getBasePrice() { return basePrice; }
    public int getImageResId() { return imageResId; }
    public double getRating() { return rating; }
    public boolean isFavorite() { return isFavorite; }

    // Setters
    public void setFavorite(boolean favorite) { isFavorite = favorite; }

    /**
     * Calculate price based on selected size.
     */
    public double getPriceForSize(Size size) {
        switch (size) {
            case SMALL:
                return basePrice - 1.00;
            case MEDIUM:
                return basePrice - 0.50;
            case LARGE:
                return basePrice;
            case EXTRA_LARGE:
                return basePrice + 0.50;
            default:
                return basePrice;
        }
    }

    /**
     * Coffee size options.
     */
    public enum Size {
        SMALL("Small"),
        MEDIUM("Medium"),
        LARGE("Large"),
        EXTRA_LARGE("X Large");

        private final String displayName;

        Size(String displayName) {
            this.displayName = displayName;
        }

        public String getDisplayName() {
            return displayName;
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Coffee coffee = (Coffee) o;
        return Objects.equals(id, coffee.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
