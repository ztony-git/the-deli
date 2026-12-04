package com.pluralsight.services;

import com.pluralsight.dtos.SandwichRequest;
import com.pluralsight.dtos.ToppingRequest;
import com.pluralsight.models.items.sandwich.Sandwich;
import com.pluralsight.models.toppings.RegularTopping;
import com.pluralsight.models.toppings.Sauce;
import com.pluralsight.models.toppings.Topping;
import com.pluralsight.models.toppings.premium.Cheese;
import com.pluralsight.models.toppings.premium.Meat;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SandwichService {
    private final OrderService orderService;

    public SandwichService(OrderService orderService) {
        this.orderService = orderService;
    }

    public void addSandwich(SandwichRequest sandwich) {
        List<Topping> toppings = new ArrayList<>();
        sandwich.getToppings().forEach(topping -> {
            toppings.add(createTopping(topping));
        });

        Sandwich sandwichObject = new Sandwich(sandwich.getType(), sandwich.getSize(), sandwich.isToasted(), toppings);

        orderService.addItem(sandwichObject);
    }

    private Topping createTopping(ToppingRequest topping) {
        return switch (topping.getCategory().toUpperCase()) {
            case "REGULAR" -> new RegularTopping(topping.getType());
            case "SAUCE" -> new Sauce(topping.getType());
            case "MEAT" -> new Meat(topping.getType(), topping.isExtra());
            case "CHEESE" -> new Cheese(topping.getType(), topping.isExtra());
            default -> throw new IllegalArgumentException("Invalid topping category");
        };
    }
}
