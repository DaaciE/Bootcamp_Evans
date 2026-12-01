package com.bobashop.models;

import com.bobashop.enums.RefresherType;
import com.bobashop.enums.Size;

import java.math.BigDecimal;

public class Refresher extends Product {
    private final RefresherType refresherType;
    private final Size size;

    public Refresher(RefresherType refresherType, Size size) {
        super(refresherType.getDisplayName());
        this.refresherType = refresherType;
        this.size = size;
    }

    @Override
    public BigDecimal getPrice() {
        BigDecimal price = BigDecimal.ZERO;

        switch (size){
            case SMALL:
                price = new BigDecimal("3.00");
                break;

            case MEDIUM:
                price = new BigDecimal("3.75");
                break;

            case LARGE:
                price = new BigDecimal("4.50");
                break;
        }
        return price;
    }

    @Override
    public String getDetails() {
        return getName() + "\nSize: " + size + " (" + size.getOunces() + "oz)";
    }
}
