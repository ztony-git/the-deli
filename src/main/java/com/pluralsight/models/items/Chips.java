package com.pluralsight.models.items;

import com.pluralsight.util.ColorUtil;

import java.math.BigDecimal;

public class Chips extends Item {
    private static final String[] options = {"Classic", "BBQ", "Sour Cream", "Salt & Vinegar"};
    public Chips(String type) {
        super(type);
    }

    public static String[] getOptions() {
        return options;
    }

    @Override
    public BigDecimal getPrice() {
        return new BigDecimal("1.50");
    }

    @Override
    public String toStringRaw() {
        return String.format("$%-5.2f | Bag of %s Chips%n", getPrice(), getType());
    }

    @Override
    public String toString() {
        return String.format("%s$%-5.2f%s | %sBag of %s Chips%s%n",
                ColorUtil.setColor(ColorUtil.MONEY), getPrice(), ColorUtil.RESET,
                ColorUtil.setColor(ColorUtil.CHIPS), getType(), ColorUtil.RESET);
    }
}
