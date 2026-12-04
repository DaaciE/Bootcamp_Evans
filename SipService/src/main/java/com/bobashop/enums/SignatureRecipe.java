package com.bobashop.enums;

import com.bobashop.models.SignatureBoba;

import java.util.List;

public enum SignatureRecipe {
    BROWN_SUGAR_BLISS("Brown Sugar Bliss", Temperature.COLD,TeaBase.BLACK,MilkType.WHOLE,Sweetness.THREE_QUARTERS,List.of(Syrup.BROWN_SUGAR),List.of(ToppingType.TAPIOCA, ToppingType.VANILLA_FOAM)),
    BERRY_IN_LOVE("Berry in Love", Temperature.COLD, TeaBase.MATCHA,MilkType.OAT,Sweetness.HALF,List.of(Syrup.STRAWBERRY),List.of(ToppingType.STRAWBERRY_PEARL, ToppingType.STRAWBERRY_FOAM,ToppingType.COCONUT_JELLY));
    //TARO_EVER_AFTER("Taro Ever After",Temperature.COLD,TeaBase.BLACK,MilkType.COCONUT,Sweetness.THREE_QUARTERS,List.of(Syrup.TARO),List.of(ToppingType.TAPIOCA, ToppingType.VANILLA_FOAM))
    //MATCHA_MADE_IN_HEAVEN("Matcha Made in Heaven",Temperature.COLD,TeaBase.MATCHA,MilkType.OAT,Sweetness.HALF,List.of(Syrup.CARAMEL),List.of(ToppingType.TAPIOCA, ToppingType.CHEESE_FOAM)

    private final String displayName;
    private final Temperature temperature;
    private final TeaBase teaBase;
    private final MilkType milkType;
    private final Sweetness sweetness;
    private final List<Syrup> syrups;
    private final List<ToppingType> toppings;

    SignatureRecipe(String displayName, Temperature temperature, TeaBase teaBase, MilkType milkType,
                    Sweetness sweetness, List<Syrup> syrups, List<ToppingType> toppings) {
        this.displayName = displayName;
        this.temperature = temperature;
        this.teaBase = teaBase;
        this.milkType = milkType;
        this.sweetness = sweetness;
        this.syrups = syrups;
        this.toppings = toppings;
    }

    public String getDisplayName() {
        return displayName;
    }

    public Temperature getTemperature() {
        return temperature;
    }

    public TeaBase getTeaBase() {
        return teaBase;
    }

    public MilkType getMilkType() {
        return milkType;
    }

    public Sweetness getSweetness() {
        return sweetness;
    }

    public List<Syrup> getSyrups() {
        return syrups;
    }

    public List<ToppingType> getToppings() {
        return toppings;
    }

    public SignatureBoba createDrink(Size size){
        SignatureBoba signatureBoba = new SignatureBoba(this, size);
        return signatureBoba;
    }

}
