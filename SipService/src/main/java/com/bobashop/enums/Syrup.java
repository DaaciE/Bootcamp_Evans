package com.bobashop.enums;

public enum Syrup {
    BROWN_SUGAR,
    STRAWBERRY,
    MANGO,
    TARO,
    VANILLA,
    HONEY,
    CARAMEL;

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
