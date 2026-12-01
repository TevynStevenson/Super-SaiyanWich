package com.pluralsight.models;

import java.math.BigDecimal;
import java.util.List;

public class Sandwich extends Product {

    private String bread;
    private int size;
    private List<String> meats;
    private List<String> cheeses;
    private List<Toppings> toppings;
    private List<String> sauces;
    private List<String> sides;
    private BigDecimal totalPrice;
    private boolean toasted;

    // Constructor
    public Sandwich(String bread,
                    int size,
                    List<String> meats,
                    List<String> cheeses,
                    List<Toppings> toppings,
                    List<String> sauces,
                    List<String> sides,
                    BigDecimal totalPrice,
                    boolean toasted) {

        super(totalPrice);

        this.bread = bread;
        this.size = size;
        this.meats = meats;
        this.cheeses = cheeses;
        this.toppings = toppings;
        this.sauces = sauces;
        this.sides = sides;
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
    public List<Toppings> getToppings() {
        return toppings;
    }

    public void setToppings(List<Toppings> toppings) {
        this.toppings = toppings;
    }

    // Sauces
    public List<String> getSauces() {
        return sauces;
    }

    public void setSauces(List<String> sauces) {
        this.sauces = sauces;
    }

    // Sides
    public List<String> getSides() {
        return sides;
    }

    public void setSides(List<String> sides) {
        this.sides = sides;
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


    // Calculate Base Sandwich Price
    private BigDecimal calculateBasePrice() {

        return switch (size) {
            case 4 -> new BigDecimal("5.50");
            case 8 -> new BigDecimal("7.00");
            case 12 -> new BigDecimal("8.50");
            default -> BigDecimal.ZERO;
        };
    }



    // ToString
    @Override
    public String toString() {
        return """

            ====================================
                  YOUR SANDWICH DETAILS
            ====================================
            Bread:          %s
            Size:           %d inch
            Meats:          %s
            Cheeses:        %s
            Toppings:       %s
            Sauces:         %s
            Sides:          %s
            Toasted:        %s
            ------------------------------------
            Total Price:    $%s
            ====================================
            """.formatted(
                bread,
                size,
                meats,
                cheeses,
                toppings,
                sauces,
                sides,
                toasted ? "Yes" : "No",
                totalPrice.setScale(2)
        );
    }
}
