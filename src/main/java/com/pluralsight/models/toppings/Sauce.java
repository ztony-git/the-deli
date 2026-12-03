package com.pluralsight.models.toppings;

import java.math.BigDecimal;

public class Sauce extends Topping {
    private static final String[] options = {"Mayo", "Mustard", "Ketchup", "Italian", "Thousand Island", "Vinaigrette", "Ranch"};
    public Sauce(String type) {
        super(type);
    }

    public static String[] getOptions() {
        return options;
    }

    @Override
    public BigDecimal getPrice(int size) {
        return BigDecimal.ZERO;
    }
}
