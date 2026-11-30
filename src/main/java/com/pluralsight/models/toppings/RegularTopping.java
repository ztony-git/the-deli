package com.pluralsight.models.toppings;

import java.math.BigDecimal;

public class RegularTopping extends Topping {
    public RegularTopping(String type) {
        super(type);
    }

    @Override
    public BigDecimal getPrice(int size) {
        return BigDecimal.ZERO;
    }
}
