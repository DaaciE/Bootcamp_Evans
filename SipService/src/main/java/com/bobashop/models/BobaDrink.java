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
    private List<Syrup> syrup = new ArrayList<>();
    private Sweetness sweetness;
    private List<Topping> topping = new ArrayList<>();

    public BobaDrink(String name, Size size, Temperature temperature, TeaBase teaBase,
                     MilkType milkType, List<Syrup> syrup, Sweetness sweetness, List<Topping> topping) {
        super(name);
        this.size = size;
        this.temperature = temperature;
        this.teaBase = teaBase;
        this.milkType = milkType;
        this.syrup = syrup;
        this.sweetness = sweetness;
        this.topping = topping;
    }

    public void addTopping(ToppingType type){
        Topping newTopping = new Topping(type, false);
        topping.add(newTopping);
    }
    public void removeTopping(ToppingType type){

        for(Topping currentTopping : topping) {
            if (currentTopping.getToppingType() == type) {
                topping.remove(currentTopping);
                return;
            }
        }
    }

    public void requestExtra(ToppingType type){}

    protected void addSyrup(Syrup syrup){}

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
        return null;
    }

    @Override
    public String getDetails() {
        return getName();
    }
}
