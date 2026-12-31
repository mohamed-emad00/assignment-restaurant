package com.line.menu;

import java.util.Objects;

public class Dish {
    private String code;
    private String dishName;
    private double price;
    private DishCategory category;
    private int numberPaid;
    public Dish(final String code , final String dishName,final double price,final DishCategory category){
        this.code = code;
        this.dishName = dishName;
        this.price = price;
        this.category = category;
        numberPaid = 0;
    }
    public void setPrice(final double price){

        this.price = price;
    }

    public String getCode() {
        return code;
    }

    public String getDishName() {
        return dishName;
    }

    public double getPrice() {
        return price;
    }

    public DishCategory getCategory() {
        return category;
    }
    public void increaseNoPaid(){
        numberPaid++;
    }


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Dish dish = (Dish) o;
        return Double.compare(price, dish.price) == 0 && Objects.equals(code, dish.code) && Objects.equals(dishName, dish.dishName) && Objects.equals(category, dish.category);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code, dishName, price, category);
    }
}
