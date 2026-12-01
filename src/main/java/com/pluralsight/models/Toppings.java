package com.pluralsight.models;

import java.math.BigDecimal;

public class Toppings extends Product {

    private String name;

    // Constructor
    public Toppings(String name, BigDecimal price) {
        super(price);
        this.name = name;
    }

    // Getter
    public String getName() {
        return name;
    }

    // Setter
    public void setName(String name) {
        this.name = name;
    }

    // ToString
    @Override
    public String toString() {
        return name;
    }
}
