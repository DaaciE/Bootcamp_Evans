package com.bobashop;

import com.bobashop.enums.*;
import com.bobashop.models.*;
import com.bobashop.persistence.ReceiptManager;

import java.io.IOException;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Order order = new Order("Jasmine");

        SignatureBoba signatureBoba =
                SignatureRecipe.BROWN_SUGAR_BLISS.createDrink(Size.MEDIUM);

        CustomBoba customBoba = new CustomBoba(
                "Custom Boba",
                Size.LARGE,
                Temperature.COLD,
                TeaBase.GREEN,
                MilkType.OAT,
                new ArrayList<>(),
                Sweetness.HALF,
                new ArrayList<>()
        );

        customBoba.selectSyrup(Syrup.MANGO);
        customBoba.addTopping(ToppingType.TAPIOCA);
        customBoba.addTopping(ToppingType.COCONUT_JELLY);
        customBoba.requestExtra(ToppingType.TAPIOCA);

        Refresher refresher = new Refresher(
                RefresherType.MANGO_PASSION, Size.MEDIUM
        );

        Snack snack = new Snack(SnackType.MOCHI);

        order.addProduct(signatureBoba);
        order.addProduct(customBoba);
        order.addProduct(refresher);
        order.addProduct(snack);

        ReceiptManager receiptManager = new ReceiptManager();

        try {
            receiptManager.saveReceipt(order);
            receiptManager.saveReceipt(order);
            System.out.println("Receipt successfully saved!");
        } catch (IOException ex) {
            System.out.println(ex.getMessage());
        }


    }
}