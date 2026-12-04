package com.pluralsight;

import com.pluralsight.models.Chips;
import com.pluralsight.models.Drink;
import com.pluralsight.models.Sandwich;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SandwichTests {

    //Test to create an 8 inch sandwich with no extras
    @Test
    public void calculateBasePrice_shouldReturnEightInchPrice() {
        Sandwich sandwich = new Sandwich(
                "White",
                8,
                List.of(),
                List.of(),
                List.of(),
                List.of(),
                List.of(),
                BigDecimal.ZERO,
                false
        );

        BigDecimal expected = new BigDecimal("7.00");

        BigDecimal actual = sandwich.calculateBasePrice();

        assertEquals(expected, actual);
    }

    //Test to make a 8 inch sandwich with Steak and extra Steak
    @Test
    public void calculateMeatPrice_shouldIncludeExtraMeat() {
        Sandwich sandwich = new Sandwich(
                "Wheat",
                8,
                List.of("Steak", "Extra Steak"),
                List.of(),
                List.of(),
                List.of(),
                List.of(),
                BigDecimal.ZERO,
                false
        );

        // 8 inch Steak = 2.00, Extra Steak = 1.00
        BigDecimal expected = new BigDecimal("3.00");

        BigDecimal actual = sandwich.calculateMeatPrice();

        assertEquals(expected, actual);
    }

    //Test to make an 8 inch sandwich with meat and cheese
    @Test
    public void calculateTotalPrice_shouldAddBaseMeatAndCheese() {
        Sandwich sandwich = new Sandwich(
                "White",
                8,
                List.of("Steak", "Extra Steak"),
                List.of("Cheddar"),
                List.of(),
                List.of(),
                List.of(),
                BigDecimal.ZERO,
                true
        );

        // Base 7.00 + Meat 3.00 + Cheese 1.50 = 11.50
        BigDecimal expected = new BigDecimal("11.50");

        BigDecimal actual = sandwich.calculateTotalPrice();

        assertEquals(expected, actual);
    }

    //Test for 8 inch sandwich with Extra meat and cheese
    @Test
    public void calculateTotalPrice_shouldAddExtraMeatAndCheese() {
        Sandwich sandwich = new Sandwich(
                "White",
                8,
                List.of("Ham", "Extra Ham"),
                List.of("PepperJack", "Extra PepperJack"),
                List.of(),
                List.of(),
                List.of(),
                BigDecimal.ZERO,
                false
        );
        //Base 7.00 + Meat 3.00 + Cheese 2.20 = 12.20
        BigDecimal expected = new BigDecimal("12.10");

        BigDecimal actual = sandwich.calculateTotalPrice();

        assertEquals(expected, actual);

    }

    @Test
    public void calculateTotalPrice_shouldAddCheeseAndExtraMeat() {
        Sandwich sandwich = new Sandwich(
                "Rye",
                12,
                List.of("Bacon","Extra Bacon"),
                List.of("Provolone"),
                List.of(),
                List.of(),
                List.of(),
                BigDecimal.ZERO,
                false
        );

        //Base 8.50 + Meat 4.50 + Cheese 2.25
        BigDecimal expected = new BigDecimal("15.25");

        BigDecimal actual = sandwich.calculateTotalPrice();

        assertEquals(expected, actual);
    }
}