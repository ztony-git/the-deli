package com.pluralsight.models.toppings.premium;

import java.math.BigDecimal;

public class Meat extends PremiumTopping {
    private static final String[] options = {"Steak", "Ham", "Salami", "Roast Beef", "Chicken", "Bacon"};
    public Meat(String type, boolean extra) {
        super(type, extra);
    }

    public static String[] getOptions() {
        return options;
    }

    @Override
    public BigDecimal getPrice(int size) {
        BigDecimal multiplier = BigDecimal.valueOf(size).divide(new BigDecimal("4.00"));

        BigDecimal price = new BigDecimal("1.00").multiply(multiplier);

        if (isExtra()) {
            price = price.add(new BigDecimal("0.50").multiply(multiplier));
        }

        return price;
    }
}
