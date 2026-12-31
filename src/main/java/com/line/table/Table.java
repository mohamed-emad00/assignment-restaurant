package com.line.table;

import com.line.menu.Dish;

import java.util.ArrayList;
import java.util.List;

public class Table {
    private int tableId;
    private List<Dish> dishes = new ArrayList<>();
    private TableStatus tableStatus;
    private List<Order> orders = new ArrayList<>();
    public Table(final int tableId){
        this.tableId = tableId;
        tableStatus = TableStatus.OPENED;
        orders.addLast(new Order(tableId));
    }
    public double addDish(final Dish dish){
        if(this.tableStatus == TableStatus.FREE ){
            throw new IllegalArgumentException("the table must be opened to add dish to it. current status: " + this.tableStatus);
        }
        dishes.add(dish);
        return getTotal();
    }
    private Dish getDish(final String dishCode){
        for(Dish dish: dishes){
            if(dish.getCode().equalsIgnoreCase(dishCode)){
                return dish;
            }
        }
        return null;
    }
    public double removeDish(final String dishCode){
        if(this.tableStatus == TableStatus.FREE){
            throw new IllegalArgumentException("the table must be opened to remove dish from it. current status: " + this.tableStatus);
        }
        Dish dish = getDish(dishCode);
        if(dish == null){
            throw new IllegalArgumentException("Dish not found with code: " + dishCode);
        }
        this.dishes.remove(dish);
        return getTotal();
    }
    public double getTotal(){
        if(this.tableStatus == TableStatus.FREE){
            throw new IllegalArgumentException("table must be opened to get its total. current status: " + this.tableStatus);
        }
        double total = 0;
        for(Dish dish : this.dishes){
            total += dish.getPrice();
        }
        return total;
    }

    public void viewTable() {
        System.out.println("Order #" + orders.getLast().getOrderId() + ", table " + tableId);
        for( int i = 0; i < dishes.size(); i++){
            System.out.println( i + 1 + " " + dishes.get(i).getDishName() + "\t"+dishes.get(i).getPrice());
        }
        System.out.println("total: " + getTotal());
    }
    public void increaseNoPaid(){
        for(Dish dish : this.dishes){
            dish.increaseNoPaid();
        }
    }
    public double closeAndPay(){
        double total = this.getTotal();
        increaseNoPaid();
        this.dishes = new ArrayList<>();
        this.tableStatus = TableStatus.FREE;
        return total;
    }
    public void reOpen(){
        this.orders.addLast(new Order(this.tableId));
        this.tableStatus = TableStatus.OPENED;
    }
}
