package com.pluralsight.models;

import com.pluralsight.ui.OrderScreen;

public class Customer {

    private int customerId;

    public Customer(int customerId) {
        this.customerId = customerId;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

}
