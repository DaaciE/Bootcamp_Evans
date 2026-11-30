package com.bobashop.enums;

public enum SnackType {
    MOCHI("Mochi"),
    ONIGIRI("Onigiri"),
    KIMBAP("Kimbap"),
    MANGO_STICKY_RICE("Mango Sticky Rice");

    private final String displayName;

    SnackType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
