package com.pluralsight.models.items;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class DrinkTest {
    @Test
    void getPrice_DrinkSmall_2d00() {
        Drink drink = new Drink("Sprite", "Small");

        BigDecimal price = drink.getPrice();

        BigDecimal expected = new BigDecimal("2.00");
        assertEquals(expected, price);
    }


    @Test
    void getPrice_DrinkMedium_2d50() {
        Drink drink = new Drink("Sprite", "Medium");

        BigDecimal price = drink.getPrice();

        BigDecimal expected = new BigDecimal("2.50");
        assertEquals(expected, price);
    }

    @Test
    void getPrice_DrinkLarge_3d00() {
        Drink drink = new Drink("Sprite", "Large");

        BigDecimal price = drink.getPrice();

        BigDecimal expected = new BigDecimal("3.00");
        assertEquals(expected, price);
    }
}