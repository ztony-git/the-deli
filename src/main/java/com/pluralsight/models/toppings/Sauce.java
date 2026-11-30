package com.pluralsight.models.toppings;

import java.math.BigDecimal;

public class Sauce extends Topping {
    public Sauce(String type) {
        super(type);
    }

    @Override
    public BigDecimal getPrice(int size) {
        return BigDecimal.ZERO;
    }
}
