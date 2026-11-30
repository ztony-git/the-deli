package com.pluralsight.models.toppings.premium;

import java.math.BigDecimal;

public class Cheese extends PremiumTopping {
    public Cheese(String type, boolean extra) {
        super(type, extra);
    }

    @Override
    public BigDecimal getPrice(int size) {
        return null;
    }
}
