package com.bobashop.models;

import com.bobashop.enums.RefresherType;
import com.bobashop.enums.Size;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class RefresherTest {

    @Test
    void getPrice() {
        Refresher refresher = new Refresher(RefresherType.MANGO_PASSION, Size.SMALL);
        BigDecimal expectedPrice = new BigDecimal("3.00");

        BigDecimal actualPrice = refresher.getPrice();

        assertEquals(expectedPrice, actualPrice);
    }

    @Test
    void getDetails() {
        Refresher refresherDetails = new Refresher(RefresherType.MANGO_PASSION, Size.SMALL);
        String expectedName = "Mango Passion Refresher\nSize: SMALL (16oz)";

        String actualDetails = refresherDetails.getDetails();

        assertEquals(expectedName,actualDetails);
    }
}