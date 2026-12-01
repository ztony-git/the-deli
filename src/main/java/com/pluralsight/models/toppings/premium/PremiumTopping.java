package com.pluralsight.models.toppings.premium;

import com.pluralsight.models.toppings.Topping;

import java.math.BigDecimal;

public class PremiumTopping extends Topping {
    private boolean extra;

    public PremiumTopping(String type, boolean extra) {
        super(type);
        this.extra = extra;
    }

    public boolean isExtra() {
        return extra;
    }

    public void setExtra(boolean extra) {
        this.extra = extra;
    }

    @Override
    public BigDecimal getPrice(int size) {
        return null;
    }

    public String toString(int size) {
        System.out.println(isExtra());
        return String.format("$%-5.2f | %s%s%n", getPrice(size), isExtra() ? "Extra " : "", getType());
    }
}
