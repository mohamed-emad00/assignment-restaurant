package com.line.customer;

import com.line.menu.Dish;

import java.util.ArrayList;
import java.util.List;

public class Customer {
    private String name;
    private String phoneNumber;
    private int points;
    private List<Dish> dishList;
    public Customer(final String name,final String phoneNumber){
        if( name == null || name.isBlank()){
            throw new IllegalArgumentException("the name must be not blank");
        }
        this.name = name;

        if(phoneNumber.length() != 11 || !phoneNumber.startsWith("01")){
            throw new IllegalArgumentException("Invalid phone number\nthe phone number must be 11 digit and starts with 01");
        }
        this.phoneNumber = phoneNumber;
        this.points = 0;
        this.dishList = new ArrayList<>();
    }

}
