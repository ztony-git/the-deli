package com.pluralsight.services;

import com.pluralsight.models.items.Item;
import com.pluralsight.models.orders.Order;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class OrderService {
    private final Order order;

    public OrderService() {
        this.order = new Order();
    }

    public void addItem(Item item) {
        order.addItem(item);
    }

    public Order getOrder() {
        return order;
    }

    public String getOrderDetails() {
        return order.getDetailsRaw();
    }
}
