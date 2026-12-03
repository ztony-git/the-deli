package com.pluralsight.models.toppings;

import java.math.BigDecimal;

public class RegularTopping extends Topping {
    private static final String[] options = {"Lettuce", "Peppers", "Onions", "Tomatoes", "Jalapeños", "Cucumbers", "Pickles", "Guacamole", "Mushrooms"};

    public RegularTopping(String type) {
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
