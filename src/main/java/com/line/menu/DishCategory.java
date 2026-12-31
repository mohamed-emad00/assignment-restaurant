package com.line.menu;

public enum DishCategory {
    MAIN("Main"),
    DESSERT("Dessert"),
    DRINK("Drinks");


    private final String label;

    DishCategory(final String label){
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
