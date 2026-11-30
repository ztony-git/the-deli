package com.pluralsight.models.items;

import java.math.BigDecimal;

public abstract class Item {
    private String type;

    public Item(String type) {
        this.type = type;
    }

    public abstract BigDecimal getPrice();
}
