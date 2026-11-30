package com.pluralsight.models.items;

import java.math.BigDecimal;

public class Chips extends Item {
    public Chips(String type) {
        super(type);
    }

    @Override
    public BigDecimal getPrice() {
        return null;
    }
}
