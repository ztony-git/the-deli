package com.pluralsight.models.toppings;

import com.pluralsight.util.ColorUtil;

import java.math.BigDecimal;

public class RegularTopping extends Topping {
    private static final String[] options = {"Lettuce", "Peppers", "Onions", "Tomatoes", "Jalapeños", "Cucumbers", "Pickles", "Guacamole", "Mushrooms"};

    public RegularTopping(String type) {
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
        return ColorUtil.coloredString(getType(), ColorUtil.REGULAR_TOPPING);
    }

    @Override
    public String toStringRaw() {
        return getType();
    }
}
