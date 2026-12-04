package com.bobashop.enums;

public enum ToppingType {
    TAPIOCA(ToppingCategory.PEARL),
    STRAWBERRY_PEARL(ToppingCategory.PEARL),
    MANGO_PEARL(ToppingCategory.PEARL),
    LYCHEE_PEARL(ToppingCategory.PEARL),
    PASSION_FRUIT_PEARL(ToppingCategory.PEARL),
    BLUEBERRY_PEARL(ToppingCategory.PEARL),
    CHEESE_FOAM(ToppingCategory.FOAM),
    VANILLA_FOAM(ToppingCategory.FOAM),
    STRAWBERRY_FOAM(ToppingCategory.FOAM),
    MATCHA_FOAM(ToppingCategory.FOAM),
    COCONUT_JELLY(ToppingCategory.REGULAR),
    GRASS_JELLY(ToppingCategory.REGULAR),
    ALOE_VERA(ToppingCategory.REGULAR),
    LYCHEE_JELLY(ToppingCategory.REGULAR),
    MANGO_JELLY(ToppingCategory.REGULAR),
    COFFEE_JELLY(ToppingCategory.REGULAR),
    RAINBOW_JELLY(ToppingCategory.REGULAR),
    RED_BEAN(ToppingCategory.REGULAR),
    CRYSTAL_BOBA(ToppingCategory.REGULAR);


    private final ToppingCategory category;

    ToppingType(ToppingCategory category) {
        this.category = category;
    }

    public ToppingCategory getCategory() {
        return category;
    }

    @Override
    public String toString() {
        String text = name().toLowerCase().replace("_", " ");
        StringBuilder result = new StringBuilder();

        for (String word : text.split(" ")) {
            if (result.length() > 0) {
                result.append(" ");
            }

            result.append(Character.toUpperCase(word.charAt(0)))
                    .append(word.substring(1));
        }

        return result.toString();
    }
}
