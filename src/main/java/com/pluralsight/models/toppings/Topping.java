package com.pluralsight.models.toppings;

import java.math.BigDecimal;

public abstract class Topping {

    private String type;

    public Topping(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public abstract BigDecimal getPrice(int size);

    @Override
    public String toString() {
        return type;
    }

    public abstract String toStringRaw();
}
