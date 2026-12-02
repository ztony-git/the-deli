package com.pluralsight.models.items;

import java.math.BigDecimal;
import java.util.Locale;

public class Chips extends Item {
    public Chips(String type) {
        super(type);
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
