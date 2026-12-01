package com.pluralsight.models.items;

import java.math.BigDecimal;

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
        return "Chips{" +
                "type='" + super.getType() + '\'' +
                "} ";
    }
}
