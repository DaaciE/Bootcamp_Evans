package com.bobashop.models;

import com.bobashop.enums.Size;
import com.bobashop.enums.ToppingCategory;
import com.bobashop.enums.ToppingType;

import java.math.BigDecimal;

public class Topping {
    private final ToppingType toppingType;
    private boolean isExtra;

    public Topping(ToppingType toppingType, boolean isExtra) {
        this.toppingType = toppingType;
        this.isExtra = isExtra;
    }

    public ToppingType getToppingType() {
        return toppingType;
    }

    public boolean isExtra() {
        return isExtra;
    }

    public void setExtra(boolean extra) {
        isExtra = extra;
    }

    public BigDecimal getPrice(Size size) {
        ToppingCategory category = toppingType.getCategory();
        BigDecimal basePrice = BigDecimal.ZERO;
        BigDecimal extraPrice = BigDecimal.ZERO;

        switch (category) {
            case PEARL:
                switch (size) {
                    case SMALL:
                        basePrice = new BigDecimal("1.00");
                        extraPrice = new BigDecimal("0.50");
                        break;

                    case MEDIUM:
                        basePrice = new BigDecimal("1.50");
                        extraPrice = new BigDecimal("0.75");
                        break;

                    case LARGE:
                        basePrice = new BigDecimal("2.00");
                        extraPrice = new BigDecimal("1.00");
                        break;
                }
                break;

            case FOAM:
                switch (size) {
                    case SMALL:
                        basePrice = new BigDecimal("0.75");
                        extraPrice = new BigDecimal("0.30");
                        break;

                    case MEDIUM:
                        basePrice = new BigDecimal("1.00");
                        extraPrice = new BigDecimal("0.50");
                        break;

                    case LARGE:
                        basePrice = new BigDecimal("1.25");
                        extraPrice = new BigDecimal("0.75");
                        break;
                }
                break;

            case REGULAR:
                switch (size) {
                    case SMALL:
                        extraPrice = new BigDecimal("0.25");
                        break;

                    case MEDIUM:
                        extraPrice = new BigDecimal("0.35");
                        break;

                    case LARGE:
                        extraPrice = new BigDecimal("0.50");
                        break;
                }
                break;
        }

        if (isExtra()) {
            return basePrice.add(extraPrice);
        } else {
            return  basePrice;
        }
    }
    }