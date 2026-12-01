package com.bobashop.models;

import java.math.BigDecimal;

public abstract class Product {
    private String name;

    public Product(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract BigDecimal getPrice();

    public abstract String getDetails();

}
