package com.pluralsight;

import com.pluralsight.models.Chips;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.math.RoundingMode;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ChipTests {

    //Add test for testing chip price
    @Test
    public void calculateTotalPrice_shouldAddChips(){
        Chips chips = new Chips(
                "Doritos Nacho Cheese",
                new BigDecimal("1.50")
        );
        BigDecimal expected = new BigDecimal("1.50");

        BigDecimal actual = chips.getPrice().setScale(2, RoundingMode.HALF_EVEN);


        assertEquals(expected, actual);
    }
}
