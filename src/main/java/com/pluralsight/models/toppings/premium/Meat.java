package com.pluralsight.models.toppings.premium;

import java.math.BigDecimal;

public class Meat extends PremiumTopping {
    public Meat(String type, boolean extra) {
        super(type, extra);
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
