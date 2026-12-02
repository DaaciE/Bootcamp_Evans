package com.bobashop.models;

import com.bobashop.enums.*;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class OrderTest {

    @Test
    void newOrderIsEmpty() {
        Order order = new Order("Jasmine");

        boolean actualResult = order.isEmpty();

        assertTrue(actualResult);
    }

    @Test
    void addProduct() {
        Order order = new Order("Jasmine");
        Snack snack = new Snack(SnackType.MOCHI);

        order.addProduct(snack);

        assertFalse(order.isEmpty());
    }

    @Test
    void singleProductTotal() {
        Order order = new Order("Jasmine");
        Snack snack = new Snack(SnackType.MOCHI);
        BigDecimal expectedTotal = new BigDecimal("3.50");

        order.addProduct(snack);
        BigDecimal actualTotal = order.getTotal();

        assertEquals(expectedTotal, actualTotal);
    }

    @Test
    void multipleProductTotal() {
        Order order = new Order("Jasmine");

        SignatureBoba boba = SignatureRecipe.BROWN_SUGAR_BLISS
                        .createDrink(Size.MEDIUM);

        Refresher refresher = new Refresher(RefresherType.MANGO_PASSION,
                        Size.MEDIUM);

        Snack snack = new Snack(SnackType.MOCHI);

        BigDecimal expectedTotal = new BigDecimal("15.25");

        order.addProduct(boba);
        order.addProduct(refresher);
        order.addProduct(snack);

        BigDecimal actualTotal = order.getTotal();

        assertEquals(expectedTotal, actualTotal);
    }

    @Test
    void removeProduct() {
        Order order = new Order("Jasmine");

        SignatureBoba boba = SignatureRecipe.BROWN_SUGAR_BLISS
                        .createDrink(Size.MEDIUM);

        Snack snack = new Snack(SnackType.MOCHI);

        order.addProduct(boba);
        order.addProduct(snack);
        BigDecimal expectedTotal = new BigDecimal("8.00");

        order.removeProduct(1);
        BigDecimal actualTotal = order.getTotal();

        assertEquals(expectedTotal, actualTotal);
    }

    @Test
    void removeAllProducts() {
        Order order = new Order("Jasmine");
        Snack snack = new Snack(SnackType.MOCHI);

        order.addProduct(snack);

        order.removeProduct(0);

        assertTrue(order.isEmpty());
        assertEquals(BigDecimal.ZERO, order.getTotal());
    }
}
