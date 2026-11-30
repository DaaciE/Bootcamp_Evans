package com.bobashop.enums;

public enum Sweetness {
    ZERO(0),
    QUARTER(25),
    HALF(50),
    THREE_QUARTERS(75),
    FULL(100);

    private final int percentage;

    Sweetness(int percentage) {
        this.percentage = percentage;
    }

    public int getPercentage() {
        return percentage;
    }
}
