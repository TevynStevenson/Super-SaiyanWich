package com.pluralsight;

import com.pluralsight.models.Drink;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class DrinkTests {

    //Add test for Large drink pricing
    @Test
    public void calculateTotalPrice_shouldAddLargeDrink(){
        Drink drink = new Drink(
                BigDecimal.ZERO,
                "Large",
                List.of("Root Beer")
        );

        BigDecimal expected = new BigDecimal("3.00");

        BigDecimal actual = drink.calculateDrinkPrice();

        assertEquals(expected, actual);
    }

    //Add test for Medium drink pricing
    @Test
    public void calculateTotalPrice_shouldAddMediumDrink(){
        Drink drink = new Drink(
                BigDecimal.ZERO,
                "Medium",
                List.of("Root Beer")
        );

        BigDecimal expected = new BigDecimal("2.50");

        BigDecimal actual = drink.calculateDrinkPrice();

        assertEquals(expected, actual);
    }

    //Add test for small drink pricing
    @Test
    public void calculateTotalPrice_shouldAddSmallDrink(){
        Drink drink = new Drink(
                BigDecimal.ZERO,
                "Small",
                List.of("Root Beer")
        );

        BigDecimal expected = new BigDecimal("2.00");

        BigDecimal actual = drink.calculateDrinkPrice();

        assertEquals(expected, actual);
    }
}
