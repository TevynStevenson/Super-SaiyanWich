package com.pluralsight.models;

import java.math.BigDecimal;
import java.util.List;

public class Sandwich extends Product {

    private String bread;
    private int size;
    private List<String> meats;
    private List<String> cheeses;
    private List<String> toppings;
    private List<String> sauces;
    private BigDecimal totalPrice;
    private boolean toasted;

    // Constructor
    public Sandwich(String bread,
                    int size,
                    List<String> meats,
                    List<String> cheeses,
                    List<String> toppings,
                    List<String> sauces,
                    BigDecimal totalPrice,
                    boolean toasted) {
        super(totalPrice);

        this.bread = bread;
        this.size = size;
        this.meats = meats;
        this.cheeses = cheeses;
        this.toppings = toppings;
        this.sauces = sauces;
        this.totalPrice = totalPrice;
        this.toasted = toasted;
    }

    // Bread
    public String getBread() {
        return bread;
    }

    public void setBread(String bread) {
        this.bread = bread;
    }

    // Size
    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    // Meats
    public List<String> getMeats() {
        return meats;
    }

    public void setMeats(List<String> meats) {
        this.meats = meats;
    }

    // Cheeses
    public List<String> getCheeses() {
        return cheeses;
    }

    public void setCheeses(List<String> cheeses) {
        this.cheeses = cheeses;
    }

    // Toppings
    public List<String> getToppings() {
        return toppings;
    }

    public void setToppings(List<String> toppings) {
        this.toppings = toppings;
    }

    // Sauces
    public List<String> getSauces() {
        return sauces;
    }

    public void setSauces(List<String> sauces) {
        this.sauces = sauces;
    }

    // Total Price
    public BigDecimal getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(BigDecimal totalPrice) {
        this.totalPrice = totalPrice;
    }

    // Toasted
    public boolean isToasted() {
        return toasted;
    }

    public void setToasted(boolean toasted) {
        this.toasted = toasted;
    }

    // ToString
    @Override
    public String toString() {
        return """
                
                ===== Sandwich Details =====
                Bread: %s
                Size: %d inch
                Meats: %s
                Cheeses: %s
                Toppings: %s
                Sauces: %s
                Toasted: %s
                Total Price: $%s
                ============================
                """.formatted(
                bread,
                size,
                meats,
                cheeses,
                toppings,
                sauces,
                toasted ? "Yes" : "No",
                totalPrice
        );
    }
}