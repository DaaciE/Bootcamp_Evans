package com.bobashop.models;

import com.bobashop.enums.*;
import jdk.swing.interop.SwingInterOpUtils;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public abstract class BobaDrink extends Product {
    private Size size;
    private Temperature temperature;
    private TeaBase teaBase;
    private MilkType milkType;
    private List<Syrup> syrups = new ArrayList<>();
    private Sweetness sweetness;
    private List<Topping> toppings = new ArrayList<>();

    public BobaDrink(String name, Size size, Temperature temperature, TeaBase teaBase,
                     MilkType milkType, List<Syrup> syrups, Sweetness sweetness, List<Topping> toppings) {
        super(name);
        this.size = size;
        this.temperature = temperature;
        this.teaBase = teaBase;
        this.milkType = milkType;
        this.syrups = syrups;
        this.sweetness = sweetness;
        this.toppings = toppings;
    }

    public Size getSize() {
        return size;
    }

    public List<Topping> getToppings() {
        return toppings;
    }

    public void addTopping(ToppingType type){
        Topping newTopping = new Topping(type, false);
        toppings.add(newTopping);
    }

    public void removeTopping(ToppingType type){
        for(Topping currentTopping : toppings) {
            if (currentTopping.getToppingType() == type) {
                toppings.remove(currentTopping);
                return;
            }
        }
    }

    public void requestExtra(ToppingType type) {
        for (Topping currentTopping : toppings) {
            if (currentTopping.getToppingType() == type) {
                currentTopping.setExtra(true);
            }
        }
    }

    protected void addSyrup(Syrup syrup){
        syrups.add(syrup);
    }

    protected void setTemperature(Temperature temperature) {
        this.temperature = temperature;
    }
    protected void setTeaBase(TeaBase teaBase) {
        this.teaBase = teaBase;
    }
    protected void setMilkType(MilkType milkType) {
        this.milkType = milkType;
    }
    protected void setSweetness(Sweetness sweetness) {
        this.sweetness = sweetness;
    }

    @Override
    public BigDecimal getPrice() {
        BigDecimal basePrice = BigDecimal.ZERO;
        BigDecimal selectedBaseToppings = BigDecimal.ZERO;

        switch (size){
            case SMALL:
                basePrice = new BigDecimal("4.50");
                break;

            case MEDIUM:
                basePrice = new BigDecimal("5.50");
                break;

            case LARGE:
                basePrice = new BigDecimal("6.50");
        }

        for (Topping currentTopping : toppings){
            selectedBaseToppings = selectedBaseToppings.add(currentTopping.getPrice(size));
        }

        BigDecimal finalTotal = basePrice.add(selectedBaseToppings);
        return finalTotal;

    }

    @Override
    public String getDetails() {
        String toppingdisplay = "";

        for(Topping details : toppings){
            if (!toppingdisplay.isEmpty()) {
                toppingdisplay += ", ";
            }
            toppingdisplay += details.getToppingType();

            if (details.isExtra()) {
                toppingdisplay += "(Extra)";
            }
        }

        return getName() + "\nSize: " + size + "(" + size.getOunces() + "oz)" +
                "\nTemperature: " + temperature + "\nTea: " + teaBase + "\nMilk: " + milkType +
                "\nSweetness: " + sweetness.getPercentage() + "%" + "\nSyrup(s): [" + syrups + "]" +
                "\nTopping(s): [" + toppingdisplay + "]";
    }
}
