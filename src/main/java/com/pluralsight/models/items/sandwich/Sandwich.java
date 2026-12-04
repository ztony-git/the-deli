package com.pluralsight.models.items.sandwich;

import com.pluralsight.models.items.Item;
import com.pluralsight.models.toppings.RegularTopping;
import com.pluralsight.models.toppings.Sauce;
import com.pluralsight.models.toppings.Topping;
import com.pluralsight.models.toppings.premium.PremiumTopping;
import com.pluralsight.util.ColorUtil;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Sandwich extends Item {
    private static final String[] breadOptions = {"White", "Wheat", "Rye", "Wrap"};
    private static final Integer[] sizeOptions = {4, 8, 12};

    private int size;
    private boolean isToasted;
    private List<Topping> toppings;

    public Sandwich(String type, int size, boolean isToasted) {
        super(type);
        this.size = size;
        this.isToasted = isToasted;
        this.toppings = new ArrayList<>();
    }

    public Sandwich(String type, int size, boolean isToasted, List<Topping> toppings) {
        super(type);
        this.size = size;
        this.isToasted = isToasted;
        this.toppings = toppings;
    }

    public static String[] getBreadOptions() {
        return breadOptions;
    }

    public static Integer[] getSizeOptions() {
        return sizeOptions;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public boolean isToasted() {
        return isToasted;
    }

    public void setToasted(boolean toasted) {
        isToasted = toasted;
    }

    public Topping getTopping(int index){
        return toppings.get(index);
    }

    public List<Topping> getToppings() {
        return toppings;
    }

    public void setToppings(List<Topping> toppings) {
        this.toppings = toppings;
    }

    public void addTopping(Topping topping) {
        this.toppings.add(topping);
    }

    public void removeTopping(int index) {
        toppings.remove(index);
    }

    @Override
    public BigDecimal getPrice() {
        BigDecimal price;

        switch (size) {
            case 4 -> price = new BigDecimal("5.50");
            case 8 -> price = new BigDecimal("7.00");
            case 12 -> price = new BigDecimal("8.50");
            default -> price = new BigDecimal("5.50");
        }

        for (Topping topping : toppings) {
            price = price.add(topping.getPrice(size));
        }

        return price;
    }

    public String toppingsToString() {
        StringBuilder builder = new StringBuilder();
        for (int i = 1; i <= toppings.size(); i++) {
            builder.append(i).append(") ").append(toppings.get(i - 1).toString()).append("\n");
        }

        return builder.toString();
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append(String.format("%s$%-5.2f%s | %s%s\" %s%s Sandwich%s%n",
                ColorUtil.setColor(ColorUtil.MONEY), getPrice(), ColorUtil.RESET,
                ColorUtil.setColor(ColorUtil.SANDWICH), size, isToasted ? "Toasted " : "", getType(), ColorUtil.RESET));
        StringBuilder sauces = new StringBuilder();
        sauces.append("\tSauces: ");
        StringBuilder regularToppings = new StringBuilder();
        regularToppings.append("\tRegular Toppings: ");
        StringBuilder premiumToppings = new StringBuilder();
        premiumToppings.append("\tPremium Toppings: \n");

        toppings.forEach(topping -> {
            if  (topping instanceof Sauce) {
                sauces.append(topping).append(", ");
            } else if  (topping instanceof RegularTopping) {
                regularToppings.append(topping).append(", ");
            } else if (topping instanceof PremiumTopping) {
                premiumToppings.append("\t").append(((PremiumTopping) topping).toString(size));
            }
        });

        builder.append(sauces, 0, sauces.lastIndexOf(",")).append("\n");
        builder.append(regularToppings, 0, regularToppings.lastIndexOf(",")).append("\n");
        builder.append(premiumToppings);

        return builder.toString();
    }


    @Override
    public String toStringRaw() {
        StringBuilder builder = new StringBuilder();
        builder.append(String.format("$%-5.2f | %s\" %s%s Sandwich%n",getPrice(), size, isToasted ? "Toasted " : "", getType()));
        StringBuilder regularToppings = new StringBuilder();
        regularToppings.append("\tRegular Toppings: ");
        StringBuilder premiumToppings = new StringBuilder();
        premiumToppings.append("\tPremium Toppings: \n");

        toppings.forEach(topping -> {
            if  (topping instanceof RegularTopping) {
                regularToppings.append(topping.toStringRaw()).append(", ");
            } else if (topping instanceof PremiumTopping) {
                premiumToppings.append("\t").append(((PremiumTopping) topping).toStringRaw(size));
            }
        });

        builder.append(regularToppings, 0, regularToppings.lastIndexOf(",")).append("\n");
        builder.append(premiumToppings);

        return builder.toString();
    }
}
