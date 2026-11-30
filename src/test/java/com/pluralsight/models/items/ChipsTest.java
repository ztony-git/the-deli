package com.pluralsight.models.items;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class ChipsTest {
    @Test
    void getPrice_AfterChipsCreated_1d50() {
        Chips chips = new Chips("Doritos");

        BigDecimal price = chips.getPrice();

        BigDecimal expectedPrice = new BigDecimal("1.50");
        assertEquals(expectedPrice, price);
    }
}