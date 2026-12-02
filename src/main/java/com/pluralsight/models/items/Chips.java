package com.pluralsight.models.items;

import java.math.BigDecimal;

public class Chips extends Item {
    private static final String[] options = {"Classic", "BBQ", "Sour Cream", "Salt & Vinegar"};
    public Chips(String type) {
        super(type);
    }

    public static String[] getOptions() {
        return options;
    }

    @Override
    public BigDecimal getPrice() {
        return new BigDecimal("1.50");
    }

    @Override
    public String toString() {
        return String.format("$%-5.2f | Bag of %s Chips%n", getPrice(), getType());
    }
}
