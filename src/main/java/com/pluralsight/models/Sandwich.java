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
    //4" - 5.50  8" - 7.00  12" - 8.50
    private BigDecimal calculateBasePrice() {

        return switch (size) {
            case 4 -> new BigDecimal("5.50");
            case 8 -> new BigDecimal("7.00");
            case 12 -> new BigDecimal("8.50");
            default -> BigDecimal.ZERO;
        };
    }

    //Calculate price by meats
    private BigDecimal calculateMeatPrice() {

        //Add meatTotal variable
        //4" 1.00  8" 2.00  12" 3.00
        //Extra meat
        //4"- .50  8" - 1.00  12" - 1.50
        BigDecimal meatTotal = BigDecimal.ZERO;

        //Add for loop to run through list of meats
        for (String meat : meats) {

            //Add if statement to see if its extra meat
            //Initialize switch statement for extra and regular meat
            if (meat.startsWith("Extra")) {
                // Extra meat prices
                //Switch(size) to change between 4",8", and 12"
                meatTotal = meatTotal.add(switch (size) {
                    case 4 -> new BigDecimal("0.50");
                    case 8 -> new BigDecimal("1.00");
                    case 12 -> new BigDecimal("1.50");
                    default -> BigDecimal.ZERO;
                });

            } else {
                // Regular meat prices
                meatTotal = meatTotal.add(switch (size) {
                    case 4 -> new BigDecimal("1.00");
                    case 8 -> new BigDecimal("2.00");
                    case 12 -> new BigDecimal("3.00");
                    default -> BigDecimal.ZERO;
                });
            }
        }

        return meatTotal;
    }

    //Add method for calculating the cheese prices
    //4" - .75  8" - 1.50  12" 2.25
    private BigDecimal calculateCheesePrice() {

        //Initialize cheeseTotal variable
        BigDecimal cheeseTotal = BigDecimal.ZERO;

        //Add for loop to cycle through list of cheeses
        for (String cheese : cheeses) {

            //Add if statement for extras
            if (cheese.startsWith("Extra")) {
                cheeseTotal = cheeseTotal.add(switch (size) {
                    case 4 -> new BigDecimal("0.30");
                    case 8 -> new BigDecimal("0.60");
                    case 12 -> new BigDecimal("0.90");
                    default -> BigDecimal.ZERO;
                });

            } else {
                cheeseTotal = cheeseTotal.add(switch(size){
                    case 4 -> new BigDecimal("0.75");
                    case 8 -> new BigDecimal("1.50");
                    case 12 -> new BigDecimal("2.25");
                    default -> BigDecimal.ZERO;
                });
            }
        }
        return cheeseTotal;
    }

    //Add method for getting the total price of everything
    private BigDecimal calculateTotalPrice() {

        //Initialize totalPrice variable
        BigDecimal totalPrice = BigDecimal.ZERO;

        //Add the base price of the sandwich
        totalPrice = totalPrice.add(calculateBasePrice());

        //Add the total price of the meats
        totalPrice = totalPrice.add(calculateMeatPrice());

        //Add the total price for the cheeses
        totalPrice = totalPrice.add(calculateCheesePrice());

        return totalPrice;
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
                Side:           %s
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
