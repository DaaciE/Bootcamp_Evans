package com.bobashop.models;

import com.bobashop.enums.*;

import java.util.ArrayList;
import java.util.List;

public class SignatureBoba extends BobaDrink {
    public SignatureBoba(SignatureRecipe recipe, Size size) {
        super(recipe.getDisplayName(), size, recipe.getTemperature(), recipe.getTeaBase(),
                recipe.getMilkType(), new ArrayList<>(), recipe.getSweetness(), new ArrayList<>());

        for(Syrup syrup : recipe.getSyrups()){
            addSyrup(syrup);
        }

        for(ToppingType toppingType : recipe.getToppings()) {
            addTopping(toppingType);
        }
    }
}