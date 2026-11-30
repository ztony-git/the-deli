package com.pluralsight.models.items;

import com.pluralsight.models.toppings.Topping;

import java.math.BigDecimal;
import java.util.ArrayList;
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
        for (Topping topping : toppings) {
            price = price.add(topping.getPrice(size));
        }

        return price;
    }
}
