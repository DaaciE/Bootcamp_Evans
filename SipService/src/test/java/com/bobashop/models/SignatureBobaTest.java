package com.bobashop.models;

import com.bobashop.enums.SignatureRecipe;
import com.bobashop.enums.Size;
import com.bobashop.enums.ToppingType;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class SignatureBobaTest {
    @Test
    void brownSugarBlissDetails() {
        SignatureBoba signatureBoba =
                SignatureRecipe.BROWN_SUGAR_BLISS.createDrink(Size.MEDIUM);

        String expectedDetails = "Brown Sugar Bliss" +
                "\nSize: MEDIUM(20oz)" +
                "\nTemperature: COLD" +
                "\nTea: BLACK" +
                "\nMilk: WHOLE" +
                "\nSweetness: 75%" +
                "\nSyrup(s): [[BROWN_SUGAR]]" +
                "\nTopping(s): [TAPIOCA, VANILLA_FOAM]";


        String actualDetails = signatureBoba.getDetails();

        assertEquals(expectedDetails, actualDetails);
    }

    @Test
    void beryyInLoveDetails() {
        SignatureBoba signatureBoba =
                SignatureRecipe.BERRY_IN_LOVE.createDrink(Size.LARGE);

        String expectedDetails = "Berry in Love" +
                "\nSize: LARGE(24oz)" +
                "\nTemperature: COLD" +
                "\nTea: MATCHA" +
                "\nMilk: OAT" +
                "\nSweetness: 50%" +
                "\nSyrup(s): [[STRAWBERRY]]" +
                "\nTopping(s): [STRAWBERRY_PEARL, STRAWBERRY_FOAM, COCONUT_JELLY]";

        String actualDetails = signatureBoba.getDetails();

        assertEquals(expectedDetails, actualDetails);
    }

    @Test
    void getSize() {
        SignatureBoba signatureBoba =
                SignatureRecipe.BROWN_SUGAR_BLISS.createDrink(Size.SMALL);

        Size expectedSize = Size.SMALL;
        Size actualSize = signatureBoba.getSize();

        assertEquals(expectedSize,actualSize);
    }
    @Test
    void getPrice() {
        // Arrange
        SignatureBoba signatureBoba =
                SignatureRecipe.BROWN_SUGAR_BLISS.createDrink(Size.MEDIUM);

        BigDecimal expectedPrice = new BigDecimal("8.00");
        BigDecimal actualPrice = signatureBoba.getPrice();

        assertEquals(expectedPrice,actualPrice);
    }
    @Test
    void addTopping() {
        SignatureBoba signatureBoba =
                SignatureRecipe.BROWN_SUGAR_BLISS.createDrink(Size.MEDIUM);

        BigDecimal expectedPrice = new BigDecimal("9.50");

        signatureBoba.addTopping(ToppingType.MANGO_PEARL);
        BigDecimal actualPrice = signatureBoba.getPrice();

        assertEquals(expectedPrice,actualPrice);


    }

    @Test
    void removeTopping() {
        SignatureBoba signatureBoba =
                SignatureRecipe.BROWN_SUGAR_BLISS.createDrink(Size.MEDIUM);

        BigDecimal expectedPrice = new BigDecimal("7.00");

        signatureBoba.removeTopping(ToppingType.VANILLA_FOAM);
        BigDecimal actualPrice = signatureBoba.getPrice();

        assertEquals(expectedPrice,actualPrice);


    }

    @Test
    void extraTopping() {
        SignatureBoba signatureBoba = SignatureRecipe.BROWN_SUGAR_BLISS.createDrink(Size.MEDIUM);
        BigDecimal expectedPrice = new BigDecimal("8.75");

        signatureBoba.requestExtra(ToppingType.TAPIOCA);
        BigDecimal actualPrice = signatureBoba.getPrice();

        assertEquals(expectedPrice,actualPrice);

    }

    @Test
    void recipeIndependence() {
        SignatureBoba firstDrink =
                SignatureRecipe.BROWN_SUGAR_BLISS.createDrink(Size.MEDIUM);

        SignatureBoba secondDrink =
                SignatureRecipe.BROWN_SUGAR_BLISS.createDrink(Size.MEDIUM);

        firstDrink.requestExtra(ToppingType.TAPIOCA);

        assertEquals(new BigDecimal("8.75"), firstDrink.getPrice());
        assertEquals(new BigDecimal("8.00"), secondDrink.getPrice());
    }
}
