package com.pluralsight.models.toppings.premium;

import java.math.BigDecimal;

public class Cheese extends PremiumTopping {
    private static final String[] options = {"American", "Provolone", "Cheddar", "Swiss"};

    public Cheese(String type, boolean extra) {
        super(type, extra);
    }

    public static String[] getOptions() {
        return options;
    }

    @Override
    public BigDecimal getPrice(int size) {
        BigDecimal multiplier = BigDecimal.valueOf(size).divide(new BigDecimal("4.00"));

        BigDecimal price = new BigDecimal("0.75").multiply(multiplier);

        if (isExtra()) {
            price = price.add(new BigDecimal("0.30").multiply(multiplier));
        }

        return price;
    }
}
