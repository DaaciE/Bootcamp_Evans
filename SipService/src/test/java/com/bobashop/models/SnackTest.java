package com.bobashop.models;

import com.bobashop.enums.SnackType;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class SnackTest {

    @Test
    void getPrice() {

        Snack snack = new Snack(SnackType.MANGO_STICKY_RICE);
        BigDecimal expectedPrice = new BigDecimal("3.50");

        BigDecimal actualPrice = snack.getPrice();

        assertEquals(expectedPrice, actualPrice);
    }

    @Test
    void getDetails() {
        Snack snack1 = new Snack(SnackType.MANGO_STICKY_RICE);
        String expectedName = "Mango Sticky Rice";

        String actualName = snack1.getName();

        assertEquals(expectedName, actualName);
    }
}