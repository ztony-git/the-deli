package com.pluralsight.services;

import com.pluralsight.models.items.Chips;
import org.springframework.stereotype.Service;

@Service
public class ChipsService {
    private final OrderService orderService;

    public ChipsService(OrderService orderService) {
        this.orderService = orderService;
    }

    public void addChips(Chips chips) {
        orderService.addItem(chips);
    }
}
