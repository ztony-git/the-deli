package com.pluralsight.models.items.sandwich;

import com.pluralsight.models.toppings.RegularTopping;
import com.pluralsight.models.toppings.Sauce;
import com.pluralsight.models.toppings.Topping;
import com.pluralsight.models.toppings.premium.Cheese;
import com.pluralsight.models.toppings.premium.Meat;

import java.util.ArrayList;
import java.util.List;

public class PhillyCheeseSteak extends Sandwich {
    public PhillyCheeseSteak() {
        super("White", 8, true, new ArrayList<>(List.of(
                new Meat("Steak", true),
                new Cheese("American Cheese", true),
                new RegularTopping("Peppers"),
                new Sauce("Mayo")
        )));
    }
}
