package com.pluralsight.models.items;

import com.pluralsight.models.toppings.RegularTopping;
import com.pluralsight.models.toppings.Sauce;
import com.pluralsight.models.toppings.Topping;
import com.pluralsight.models.toppings.premium.Cheese;
import com.pluralsight.models.toppings.premium.Meat;
import com.pluralsight.models.toppings.premium.PremiumTopping;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Sandwich extends Item {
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

    public List<Topping> getToppings() {
        return toppings;
    }

    public void setToppings(List<Topping> toppings) {
        this.toppings = toppings;
    }

    public void addTopping(Topping topping) {
        this.toppings.add(topping);
    }

    public void removeTopping(Topping topping) {
        this.toppings.remove(topping);
    }

    @Override
    public BigDecimal getPrice() {
        BigDecimal price = BigDecimal.ZERO;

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

    @Override
    public String toString() {
//        StringBuilder builder = new StringBuilder();
//        builder.append("Sandwich [");
//        builder.append("size=" + size + ", ");
//        builder.append("isToasted=" + isToasted + ", ");
//        builder.append("toppings=");
//        StringBuilder meats = new StringBuilder();
//        meats.append("Meat [");
//        StringBuilder cheeses = new StringBuilder();
//        cheeses.append("Cheese [");
//        StringBuilder sauces = new StringBuilder();
//        sauces.append("Sauce [");
//        StringBuilder regularToppings = new StringBuilder();
//        regularToppings.append("RegularTopping [");
//
//        toppings.stream().forEach(topping -> {
//           if(topping instanceof Meat) {
//               meats.append("type=" + topping.getType() + ", ");
//               meats.append("extra=" + ((Meat) topping).isExtra() + ", ");
//           } else if (topping instanceof Cheese) {
//               cheeses.append("type=" + topping.getType() + ", ");
//               cheeses.append("extra=" + ((Cheese) topping).isExtra() + ", ");
//           } else if (topping instanceof Sauce) {
//               sauces.append("type=" + topping.getType() + ", ");
//           } else if (topping instanceof RegularTopping) {
//               regularToppings.append("type=" + topping.getType() + ", ");
//           }
//        });
//
//        builder.append(meats.substring(0, meats.lastIndexOf(",")) + "]");
//        builder.append(cheeses.substring(0, cheeses.lastIndexOf(",")) + "]");
//        builder.append(sauces.substring(0, sauces.lastIndexOf(",")) + "]");
//        builder.append(regularToppings.substring(0, regularToppings.lastIndexOf(",")) + "]");
//
//        builder.append("]");
        StringBuilder builder = new StringBuilder();
        builder.append(String.format("$%-5.2f | %s\" %s%s Sandwich%n", getPrice(), size, isToasted ? "Toasted " : "", getType()));
        StringBuilder regularToppings = new StringBuilder();
        regularToppings.append("\tRegular Toppings: ");
        StringBuilder premiumToppings = new StringBuilder();
        premiumToppings.append("\tPremium Toppings: \n");

        toppings.forEach(topping -> {
            if  (topping instanceof RegularTopping) {
                regularToppings.append(topping + ", ");
            } else if (topping instanceof PremiumTopping) {
                premiumToppings.append("\t" + ((PremiumTopping) topping).toString(size));
            }
        });

        builder.append(regularToppings, 0, regularToppings.lastIndexOf(",")).append("\n");
        builder.append(premiumToppings);

        return builder.toString();
    }
}
