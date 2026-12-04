package com.pluralsight.models.toppings.premium;

import com.pluralsight.util.ColorUtil;

import java.math.BigDecimal;

public class Meat extends PremiumTopping {
    private static final String[] options = {"Steak", "Ham", "Salami", "Roast Beef", "Chicken", "Bacon"};
    public Meat(String type, boolean extra) {
        super(type, extra);
    }

    public static String[] getOptions() {
        return options;
    }

    @Override
    public BigDecimal getPrice(int size) {
        BigDecimal multiplier = BigDecimal.valueOf(size).divide(new BigDecimal("4.00"));

        BigDecimal price = new BigDecimal("1.00").multiply(multiplier);

        if (isExtra()) {
            price = price.add(new BigDecimal("0.50").multiply(multiplier));
        }

        return price;
    }

    @Override
    public String toString() {
        return ColorUtil.coloredString(getType(), ColorUtil.MEAT);
    }

    @Override
    public String toString(int size) {
        return String.format("%s$%-4.2f%s | %s%s%n", ColorUtil.setColor(ColorUtil.MONEY), getPrice(size), ColorUtil.RESET,
                isExtra() ? ColorUtil.coloredString("Extra ", ColorUtil.MEAT) : "",
                ColorUtil.coloredString(getType(), ColorUtil.MEAT));
    }

    @Override
    public String toStringRaw(int size) {
        return String.format("$%-4.2f | %s%s%n", getPrice(size), isExtra() ? "Extra " : "", getType());
    }
}
