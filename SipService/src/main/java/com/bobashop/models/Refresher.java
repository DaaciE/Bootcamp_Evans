package com.bobashop.models;

import com.bobashop.enums.RefresherType;
import com.bobashop.enums.Size;

import java.math.BigDecimal;

public class Refresher extends Product {
    private final RefresherType refresherType;
    private final Size size;

    public Refresher(String name, RefresherType refresherType, Size size) {
        super(name);
        this.refresherType = refresherType;
        this.size = size;
    }

    @Override
    public BigDecimal getPrice() {
        return  null;
    }


    @Override
    public String getDetails() {
            return getName();
    }
}
