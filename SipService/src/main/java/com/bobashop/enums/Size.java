package com.bobashop.enums;

public enum Size {
    SMALL(16),
    MEDIUM(20),
    LARGE(24);

    private final int ounces;

    Size(int ounces) {
        this.ounces = ounces;
    }

    public int getOunces() {
        return ounces;
    }
}
