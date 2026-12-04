package com.pluralsight.dtos;

import com.pluralsight.models.toppings.RegularTopping;
import com.pluralsight.models.toppings.Sauce;
import com.pluralsight.models.toppings.Topping;
import com.pluralsight.models.toppings.premium.Cheese;
import com.pluralsight.models.toppings.premium.Meat;

import java.util.List;

public class SandwichRequest {
    private String type;
    private int size;
    private boolean toasted;
    private List<ToppingRequest> toppings;

    public SandwichRequest() {
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public boolean isToasted() {
        return toasted;
    }

    public void setToasted(boolean toasted) {
        this.toasted = toasted;
    }

    public List<ToppingRequest> getToppings() {
        return toppings;
    }

    public void setToppings(List<ToppingRequest> toppings) {
        this.toppings = toppings;
    }
}
