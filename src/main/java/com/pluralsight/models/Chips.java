package com.pluralsight.models;

import java.math.BigDecimal;

public class Chips extends Product {

    //Initialize chipType variable
    private String chipType;

    //Generate Constructor for chips
    //Super price
    public Chips(String chipType, BigDecimal price) {
        super(price);
        this.chipType = chipType;
    }

    public String getChipType() {
        return chipType;
    }

    public void setChipType(String chipType) {
        this.chipType = chipType;
    }

    // ToString
    @Override
    public String toString() {
        return """
                
                ===== Chip Details =====
                Chip Flavor: %s
                Price: $%s
                ========================
                """.formatted(
                chipType,
                getPrice().setScale(2)
        );
    }
}
