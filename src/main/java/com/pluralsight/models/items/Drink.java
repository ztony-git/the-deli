package com.pluralsight.models.items;

import com.pluralsight.util.ColorUtil;

import java.math.BigDecimal;

public class Drink extends Item {
    private static final String[] drinkOptions = {"Cola", "Lemonade", "Iced Tea", "Water"};
    private static final String[] sizeOptions = {"Small", "Medium", "Large"};
    private String size;

    public Drink(String type, String size) {
        super(type);
        this.size = size;
    }

    public static String[] getDrinkOptions() {
        return drinkOptions;
    }

    public static String[] getSizeOptions() {
        return sizeOptions;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    @Override
    public BigDecimal getPrice() {
        return switch (size) {
            case "Small" -> new BigDecimal("2.00");
            case "Medium" -> new BigDecimal("2.50");
            case "Large" -> new BigDecimal("3.00");
            default -> new BigDecimal("2.00");
        };
    }

    @Override
    public String toStringRaw() {
        return String.format("$%-5.2f | %s %s%n",getPrice(), size, getType());
    }

    @Override
    public String toString() {
        return String.format("%s$%-5.2f%s | %s%s %s%s%n",
                ColorUtil.setColor(ColorUtil.MONEY), getPrice(), ColorUtil.RESET,
                ColorUtil.setColor(ColorUtil.DRINK), size, getType(), ColorUtil.RESET);
    }
}
