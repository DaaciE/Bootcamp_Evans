package com.bobashop.models;

import com.bobashop.enums.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.management.MonitorInfo;
import java.math.BigDecimal;
import java.util.ArrayList;


class CustomBobaTest {

    @Test
    void changeTemperature() {
        CustomBoba customBoba = new CustomBoba(
                "Custom Boba",
                Size.MEDIUM,
                Temperature.COLD,
                TeaBase.BLACK,
                MilkType.OAT,
                new ArrayList<>(),
                Sweetness.HALF,
                new ArrayList<>());

        customBoba.changeTemperature(Temperature.HOT);

        System.out.println(customBoba.getDetails());
        assertTrue(customBoba.getDetails().contains("Temperature: HOT"));




    }

    @Test
    void changeTeaBase() {
        CustomBoba customBoba = new CustomBoba(
                "Custom Boba",
                Size.MEDIUM,
                Temperature.COLD,
                TeaBase.BLACK,
                MilkType.OAT,
                new ArrayList<>(),
                Sweetness.HALF,
                new ArrayList<>());

        customBoba.changeTeaBase(TeaBase.OOLONG);

        System.out.println(customBoba.getDetails());
        assertTrue(customBoba.getDetails().contains("Tea: OOLONG"));
    }

    @Test
    void changeMilk() {
        CustomBoba customBoba = new CustomBoba(
                "Custom Boba",
                Size.MEDIUM,
                Temperature.COLD,
                TeaBase.BLACK,
                MilkType.OAT,
                new ArrayList<>(),
                Sweetness.HALF,
                new ArrayList<>());

        customBoba.changeMilk(MilkType.ALMOND);

        System.out.println(customBoba.getDetails());
        assertTrue(customBoba.getDetails().contains("Milk: ALMOND"));
    }

    @Test
    void changeSweetness() {
        CustomBoba customBoba = new CustomBoba(
                "Custom Boba",
                Size.MEDIUM,
                Temperature.COLD,
                TeaBase.BLACK,
                MilkType.OAT,
                new ArrayList<>(),
                Sweetness.HALF,
                new ArrayList<>());

        customBoba.changeSweetness(Sweetness.ZERO);

        System.out.println(customBoba.getDetails());
        assertTrue(customBoba.getDetails().contains("Sweetness: 0%"));
    }

    @Test
    void selectSyrup() {
        CustomBoba customBoba = new CustomBoba(
                "Custom Boba",
                Size.MEDIUM,
                Temperature.COLD,
                TeaBase.BLACK,
                MilkType.OAT,
                new ArrayList<>(),
                Sweetness.HALF,
                new ArrayList<>());

        customBoba.selectSyrup(Syrup.BROWN_SUGAR);

        System.out.println(customBoba.getDetails());
        assertTrue(customBoba.getDetails().contains("Syrup(s): [[BROWN_SUGAR]]"));
    }

    @Test
    void selectMultipleSyrups(){
        CustomBoba customBoba = new CustomBoba(
                "Custom Boba",
                Size.MEDIUM,
                Temperature.COLD,
                TeaBase.BLACK,
                MilkType.OAT,
                new ArrayList<>(),
                Sweetness.HALF,
                new ArrayList<>()
        );

        customBoba.selectSyrup(Syrup.BROWN_SUGAR);
        customBoba.selectSyrup(Syrup.VANILLA);

        System.out.println(customBoba.getDetails());
        assertTrue(customBoba.getDetails().contains("Syrup(s): [[BROWN_SUGAR, VANILLA]]"));

    }


    @Test
    void getBasePriceWithoutToppings(){
        CustomBoba customBoba = new CustomBoba(
                "Custom Boba",
                Size.MEDIUM,
                Temperature.COLD,
                TeaBase.BLACK,
                MilkType.OAT,
                new ArrayList<>(),
                Sweetness.HALF,
                new ArrayList<>()
        );
        BigDecimal expectedPrice = new BigDecimal("5.50");

        BigDecimal actualPrice = customBoba.getPrice();

        assertEquals(expectedPrice, actualPrice);
    }

    @Test
    void getPriceWithMultipleToppings(){
        CustomBoba customBoba = new CustomBoba(
                "Custom Boba",
                Size.MEDIUM,
                Temperature.COLD,
                TeaBase.BLACK,
                MilkType.OAT,
                new ArrayList<>(),
                Sweetness.HALF,
                new ArrayList<>()
        );

        customBoba.addTopping(ToppingType.TAPIOCA);
        customBoba.addTopping(ToppingType.CHEESE_FOAM);

        BigDecimal expectedPrice = new BigDecimal("8.00");
        BigDecimal actualPrice = customBoba.getPrice();

        assertEquals(expectedPrice,actualPrice);
    }

    @Test
    void getPriceWithExtraToppings(){
        CustomBoba customBoba = new CustomBoba(
                "Custom Boba",
                Size.MEDIUM,
                Temperature.COLD,
                TeaBase.BLACK,
                MilkType.OAT,
                new ArrayList<>(),
                Sweetness.HALF,
                new ArrayList<>()
        );

        customBoba.addTopping(ToppingType.TAPIOCA);
        customBoba.requestExtra(ToppingType.TAPIOCA);
        customBoba.addTopping(ToppingType.CHEESE_FOAM);

        BigDecimal expectedPrice = new BigDecimal("8.75");
        BigDecimal actualPrice = customBoba.getPrice();

        assertEquals(expectedPrice,actualPrice);
    }

    @Test
    void getPriceAfterRemovingTopping(){
        CustomBoba customBoba = new CustomBoba(
                "Custom Boba",
                Size.MEDIUM,
                Temperature.COLD,
                TeaBase.BLACK,
                MilkType.OAT,
                new ArrayList<>(),
                Sweetness.HALF,
                new ArrayList<>()
        );

        customBoba.addTopping(ToppingType.TAPIOCA);
        customBoba.requestExtra(ToppingType.TAPIOCA);
        customBoba.addTopping(ToppingType.CHEESE_FOAM);
        customBoba.removeTopping(ToppingType.CHEESE_FOAM);

        BigDecimal expectedPrice = new BigDecimal("7.75");
        BigDecimal actualPrice = customBoba.getPrice();

        assertEquals(expectedPrice,actualPrice);
    }

    @Test
    void getDetails(){
        CustomBoba customBoba = new CustomBoba(
                "Custom Boba",
                Size.MEDIUM,
                Temperature.COLD,
                TeaBase.BLACK,
                MilkType.OAT,
                new ArrayList<>(),
                Sweetness.HALF,
                new ArrayList<>()
        );

        customBoba.addTopping(ToppingType.TAPIOCA);
        customBoba.requestExtra(ToppingType.TAPIOCA);
        customBoba.addTopping(ToppingType.CHEESE_FOAM);

        System.out.println(customBoba.getDetails());
        assertTrue(customBoba.getDetails().contains("Topping(s): [TAPIOCA(Extra), CHEESE_FOAM]"));

}

@Test
    void getSize(){
    CustomBoba customBoba = new CustomBoba(
            "Custom Boba",
            Size.MEDIUM,
            Temperature.COLD,
            TeaBase.BLACK,
            MilkType.OAT,
            new ArrayList<>(),
            Sweetness.HALF,
            new ArrayList<>());

    Size expectedSize = Size.MEDIUM;
    Size actualSize = customBoba.getSize();

    System.out.println(customBoba.getSize());
    assertEquals(expectedSize, actualSize);

}
}