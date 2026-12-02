package com.pluralsight.models;

import com.pluralsight.ui.OrderScreen;
import java.util.Random;

public class Customer {

    //Add variable for customerID
    private int customerId;

    //Add variable for the next customer
    private static int nextCustomerId = 1;

    //Generate constructor for the customer
    public Customer() {
        this.customerId = nextCustomerId;

        //++ to get the next number for customerId
        nextCustomerId++;

    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    //Add method to place an order
    public Order placeOrder(){
        Order order = new Order(this);
        return order;
    }

}
