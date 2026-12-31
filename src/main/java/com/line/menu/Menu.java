package com.line.menu;

import java.util.ArrayList;
import java.util.List;

public class Menu {
    private List<Dish> dishList = new ArrayList<>();

    public Dish getDish(final String code){
        for(Dish dish : dishList){
            if(dish.getCode().equalsIgnoreCase(code)){
                return dish;
            }
        }
        return null;
    }

    public boolean addDish(final String code , final String dishName,final double price,final DishCategory category){
         Dish dish = getDish(code);
         if(dish != null){
             throw new IllegalArgumentException("Invalid code\ndish with code: " + code + "already exists");
         }
         if(dishName == null || dishName.isBlank()){
             throw new IllegalArgumentException("Invalid dish name\nMust be not null");
         }
         if(price < 0){
             throw new IllegalArgumentException("Invalid price\nMust be greater than zero");
         }
         if(category == null){
             throw new IllegalArgumentException("Invalid category\nMust be not null");
         }
         this.dishList.add(new Dish(code,dishName,price,category));
         return true;
    }
    public boolean updatePrice(final String code , final double newPrice){
        Dish dish = getDish(code);
        if(dish == null){
            throw new IllegalArgumentException("Invalid code\nthere is no dish with code: " + code);
        }
        if(newPrice <= 0){
            throw new IllegalArgumentException("Error Invalid price\nMust be greater than zero");
        }
        dish.setPrice(newPrice);
        return true;
    }
    private int getDishIndex(final String code){
        for(int i=0 ; i < this.dishList.size();i++){
            if(this.dishList.get(i).getCode().equalsIgnoreCase(code)){
                return i;
            }
        }
        return -1;
    }
    public boolean removeDish(final String code){
        int index = getDishIndex(code);
        if(index < 0){
            throw new IllegalArgumentException("Invalid dish code\nthere is no dish with code: " + code);
        }
        this.dishList.remove(index);
        return true;
    }
    public void printAllDishes(){
        System.out.println("Code  Dish\t\t\t\t Price(EGP)\tCategory");
        for(Dish dish : this.dishList){
            System.out.println(dish.getCode() + "\t\t" + dish.getDishName() + "\t\t\t" + dish.getPrice() + "\t\t" +dish.getCategory().getLabel());
        }
    }


}
