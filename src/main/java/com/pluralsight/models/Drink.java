package com.pluralsight.models;

import java.math.BigDecimal;
import java.util.List;

public class Drink extends Product{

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

    // ToString
    @Override
    public String toString() {
        return """
                
                ===== Drink Details =====
                Size: %s
                Flavor: %s
                ============================
                """.formatted(
                size,
                flavor
        );
    }
}
