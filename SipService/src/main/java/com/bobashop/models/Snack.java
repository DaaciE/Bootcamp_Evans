package com.bobashop.models;

import com.bobashop.enums.SnackType;

import java.math.BigDecimal;

public class Snack extends Product {
    private final SnackType snackType;
    private static final BigDecimal PRICE = new BigDecimal("3.50");

    public Snack( SnackType snackType) {
        super(snackType.getDisplayName());
        this.snackType = snackType;
    }

    @Override
    public BigDecimal getPrice() {
        return PRICE;
    }

    @Override
    public String getDetails() {
        return getName();
    }
}
