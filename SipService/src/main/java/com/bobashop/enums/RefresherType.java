package com.bobashop.enums;

public enum RefresherType {
    STRAWBERRY_LEMONADE("Strawberry Lemonade Refresher"),
    MANGO_PASSION("Mango Passion Refresher"),
    PEACH_HIBISCUS("Peach Hibiscus Refresher"),
    BLUEBERRY_BREEZE("Blueberry Breeze Refresher");

    private final String displayName;

    RefresherType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
