package com.bobashop.models;

import com.bobashop.enums.Size;
import com.bobashop.enums.ToppingType;
import org.junit.Assert;
import org.junit.Test;

import java.math.BigDecimal;
import java.math.BigInteger;

import static org.junit.Assert.assertEquals;

class ToppingTest {

    @org.junit.jupiter.api.Test

    @Test
    void getPrice() {
        Topping topping = new Topping(ToppingType.COCONUT_JELLY, false);
        Topping topping1 = new Topping(ToppingType.COCONUT_JELLY, true);

        BigDecimal expectedPrice = new BigDecimal("0.50");


        BigDecimal actualPrice = topping1.getPrice(Size.LARGE);

        assertEquals(expectedPrice, actualPrice);






    }
}