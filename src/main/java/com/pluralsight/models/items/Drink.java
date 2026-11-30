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
        return null;
    }
}
