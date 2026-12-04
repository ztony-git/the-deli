package com.pluralsight.services;

import com.pluralsight.models.items.Drink;
import org.springframework.stereotype.Service;

@Service
public class DrinkService {
    private final OrderService orderService;

    public DrinkService(OrderService orderService) {
        this.orderService = orderService;
    }

    public void addDrink(Drink drink) {
        orderService.addItem(drink);
    }
}
