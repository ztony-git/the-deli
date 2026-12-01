package com.pluralsight.models.items;

import java.math.BigDecimal;

public class Drink extends Item {
    private String size;

    public Drink(String type, String size) {
        super(type);
        this.size = size;
    }

    @Override
    public BigDecimal getPrice() {
        return switch (size) {
            case "Small" -> new BigDecimal("2.00");
            case "Medium" -> new BigDecimal("2.50");
            case "Large" -> new BigDecimal("3.00");
            default -> new BigDecimal("2.00");
        };
    }

    @Override
    public String toString() {
        return "Drink{" +
                "type='" + super.getType() + '\'' +
                "size='" + size + '\'' +
                "} ";
    }
}
