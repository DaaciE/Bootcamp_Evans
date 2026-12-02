package com.bobashop.models;

import com.bobashop.enums.*;

import java.util.List;

public class CustomBoba extends BobaDrink {
    public CustomBoba(String name, Size size, Temperature temperature, TeaBase teaBase, MilkType milkType, List<Syrup> syrups, Sweetness sweetness, List<Topping> toppings) {
        super(name, size, temperature, teaBase, milkType, syrups, sweetness, toppings);
    }

    public void changeTemperature(Temperature temperature){
        setTemperature(temperature);
    }
    public void changeTeaBase(TeaBase teaBase){
        setTeaBase(teaBase);
    }
    public void changeMilk(MilkType milkType){
        setMilkType(milkType);
    }
    public void changeSweetness(Sweetness sweetness){
        setSweetness(sweetness);
    }
    public void selectSyrup (Syrup syrup){
        addSyrup(syrup);
    }

}
