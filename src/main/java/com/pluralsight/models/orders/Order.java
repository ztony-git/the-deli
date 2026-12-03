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

    public Item getItem(int index){
        return items.size() > index ? items.get(index) : null;
    }

    public void addItem(Item item) {
        this.items.add(item);
    }

    public void removeItem(int index) {
        this.items.remove(index);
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
        for (int i = 1; i <= items.size(); i++) {
            sb.append(i).append(". ").append(items.get(i-1).toString());
        }

        return sb.toString();
    }

    public String getDetailsRaw() {
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= items.size(); i++) {
            sb.append(i).append(". ").append(items.get(i-1).toStringRaw());
        }

        return sb.toString();
    }

    public boolean isEmpty() {
        return this.items.isEmpty();
    }
}
