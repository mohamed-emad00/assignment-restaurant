package com.line.table;

public class Order {
    private static int orderCounter = 1000;
    private int orderId;
    public Order(final int noTable){
        orderId = ++orderCounter;
        System.out.print("Order #"+ orderId + "opened for table" +noTable);
    }
    public int getOrderId(){
        return orderId;
    }
}
