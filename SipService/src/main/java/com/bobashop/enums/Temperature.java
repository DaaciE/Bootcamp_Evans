package com.bobashop.enums;

public enum Temperature {
    COLD,
    HOT;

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
