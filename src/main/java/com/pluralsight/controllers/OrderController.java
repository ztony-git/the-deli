package com.pluralsight.controllers;

import com.pluralsight.dtos.SandwichRequest;
import com.pluralsight.models.items.Chips;
import com.pluralsight.models.items.Drink;
import com.pluralsight.models.items.sandwich.Sandwich;
import com.pluralsight.services.ChipsService;
import com.pluralsight.services.DrinkService;
import com.pluralsight.services.OrderService;
import com.pluralsight.services.SandwichService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/order")
public class OrderController {
    private final OrderService orderService;
    private final DrinkService drinkService;
    private final SandwichService sandwichService;
    private final ChipsService chipsService;

    public OrderController(OrderService orderService, DrinkService drinkService, SandwichService sandwichService, ChipsService chipsService) {
        this.orderService = orderService;
        this.drinkService = drinkService;
        this.sandwichService = sandwichService;
        this.chipsService = chipsService;
    }

    @GetMapping
    public String getOrderDetails() {
        return orderService.getOrderDetails();
    }

    @PostMapping("/sandwich")
    public void addSandwich(@RequestBody SandwichRequest sandwich) {
        sandwichService.addSandwich(sandwich);
    }

    @PostMapping("/drink")
    public void addDrink(@RequestBody Drink drink) {
        drinkService.addDrink(drink);
    }

    @PostMapping("/chips")
    public void addChips(@RequestBody Chips chips) {
        chipsService.addChips(chips);
    }
}
