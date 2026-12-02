package com.pluralsight.models;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Order {

    //Add variable to get unique orderId
    private static int nextOrderId = 1;

    //Initialize variables for order
    private int orderId;
    private Customer customer;
    private LocalDateTime orderDateTime;

    //Add new arrayList for sandwiches,drinks, and chips
    private List<Product> orderItems = new ArrayList<>();

    //Generate constructor for Order
    public Order(Customer customer) {

        this.orderId = nextOrderId;
        nextOrderId++;

        this.customer = customer;

        this.orderDateTime = LocalDateTime.now();
    }

    public int getOrderId() {
        return orderId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public LocalDateTime getOrderDateTime() {
        return orderDateTime;
    }

    public List<Product> getOrderItems() {
        return orderItems;
    }

    //Add method to add an item to the list
    public void addItem(Product product){
        orderItems.add(product);
    }

    //Add method for calculating the total
    public BigDecimal calculateTotal(){

        //Initialize variable for BigDecimal total
        BigDecimal total = BigDecimal.ZERO;

        //Add for loop to loop through all the products stored
        for (Product product : orderItems) {
            if (product.getPrice() != null) {
                total = total.add(product.getPrice());
            }
        }
        return total;
    }
}