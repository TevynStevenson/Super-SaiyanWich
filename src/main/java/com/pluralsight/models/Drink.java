package com.pluralsight.models;

import java.math.BigDecimal;
import java.util.List;

public class Drink extends Product {

    //Initialize variables for Size and Flavor
    private String size;
    private List<String> flavor;

    //Generate constructor for Drink
    //Add super to extend product class
    public Drink(BigDecimal price, String size, List<String> flavor) {
        super(price);
        this.size = size;
        this.flavor = flavor;
    }

    //Size
    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    //Flavor
    public List<String> getFlavor() {
        return flavor;
    }

    public void setFlavor(List<String> flavor) {
        this.flavor = flavor;
    }

    // Calculate Drink Price
    public BigDecimal calculateDrinkPrice() {

        return switch (size) {
            case "Small" -> new BigDecimal("2.00");
            case "Medium" -> new BigDecimal("2.50");
            case "Large" -> new BigDecimal("3.00");
            default -> BigDecimal.ZERO;
        };
    }

    // ToString
    @Override
    public String toString() {
        return """
                
                ===== Drink Details =====
                Size: %s
                Flavor: %s
                Price: $%s
                ============================
                """.formatted(
                size,
                flavor,
                getPrice().setScale(2)
        );
    }
}
