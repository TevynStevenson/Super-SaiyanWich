package com.pluralsight.ui;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ChipScreen {

    //Initialize static scanner to be able to run throughout entire class
    static Scanner input = new Scanner(System.in);

    //Add method for selecting chip type
    public static String selectChips() {

        System.out.println("""
                ===== Select Your Chips =====
                1) Lay's Classic
                2) Doritos Nacho Cheese
                3) Ruffles Original
                4) Cheetos Crunchy
                5) Spicy Dill Pickle
                6) No Chips
                """);

        int choice = input.nextInt();

        return switch (choice) {
            case 1 -> "Lay's Classic";
            case 2 -> "Doritos Nacho Cheese";
            case 3 -> "Ruffles Original";
            case 4 -> "Cheetos Crunchy";
            case 5 -> "Spicy Dill Pickle";
            case 6 -> "No Chips";
            default -> {
                System.out.println("Invalid selection.");
                yield selectChips();
            }
        };
    }
}