package com.pluralsight.models;

import java.math.BigDecimal;

public abstract class Product {

    // Variables shared by all products
    protected BigDecimal price;

    // Constructor
    public Product(BigDecimal price) {
        this.price = price;
    }

    // Getter
    public BigDecimal getPrice() {
        return price;
    }

    // Setter
    public void setPrice(BigDecimal price) {
        this.price = price;
    }
}

