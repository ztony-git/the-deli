package com.pluralsight.models.items.sandwich;

import com.pluralsight.models.toppings.RegularTopping;
import com.pluralsight.models.toppings.Sauce;
import com.pluralsight.models.toppings.Topping;
import com.pluralsight.models.toppings.premium.Cheese;
import com.pluralsight.models.toppings.premium.Meat;

import java.util.ArrayList;
import java.util.List;

public class BLT extends Sandwich {
    public BLT() {
        super("White", 8, true, new ArrayList<>(List.of(
                new Meat("Bacon", true),
                new Cheese("Cheddar", true),
                new RegularTopping("Lettuce"),
                new RegularTopping("Tomato"),
                new Sauce("Ranch")
        )));
    }
}
