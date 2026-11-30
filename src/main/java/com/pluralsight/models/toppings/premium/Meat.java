package com.pluralsight.models.toppings.premium;

import java.math.BigDecimal;

public class Meat extends PremiumTopping {
    public Meat(String type, boolean extra) {
        super(type, extra);
    }

    @Override
    public BigDecimal getPrice(int size) {
        return null;
    }
}
