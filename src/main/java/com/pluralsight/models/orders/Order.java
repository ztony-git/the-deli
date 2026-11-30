package com.pluralsight.models.orders;

import com.pluralsight.models.items.Item;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private List<Item> items;

    public Order() {
        this.items = new ArrayList<>();
    }

    public void addItem(Item item) {
        this.items.add(item);
    }

    public BigDecimal getTotal() {
        BigDecimal total = BigDecimal.ZERO;
        for (Item item : this.items) {
            total = total.add(item.getPrice());
        }

        return total;
    }

    public String getDetails() {
        StringBuilder sb = new StringBuilder();
        for (Item item : this.items) {
            sb.append(item.toString()).append("\n");
        }

        return sb.toString();
    }

    public boolean isEmpty() {
        return this.items.isEmpty();
    }
}
