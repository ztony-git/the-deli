package com.pluralsight.models.toppings;

import com.pluralsight.util.ColorUtil;

import java.math.BigDecimal;

public class Sauce extends Topping {
    private static final String[] options = {"Mayo", "Mustard", "Ketchup", "Italian", "Thousand Island", "Vinaigrette", "Ranch"};
    public Sauce(String type) {
        super(type);
    }

    public static String[] getOptions() {
        return options;
    }

    @Override
    public BigDecimal getPrice(int size) {
        return BigDecimal.ZERO;
    }

    @Override
    public String toString() {
        return ColorUtil.coloredString(getType(), ColorUtil.SAUCE);
    }

    @Override
    public String toStringRaw() {
        return getType();
    }
}
