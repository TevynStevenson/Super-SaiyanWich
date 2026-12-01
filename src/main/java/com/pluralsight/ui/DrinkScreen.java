package com.pluralsight.ui;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DrinkScreen {
    //Add static scanner to pass throughout entire class
    static Scanner input = new Scanner(System.in);

    //Add method for selecting drink size
    public static String selectSize() {

        //Prompt user for selection of size for drink
        System.out.println("""
                Please enter the size of the drink you would like:\s
                Small
                Medium
                Large""");

        //Save users input
        String size = input.nextLine();

        return switch (size) {
            case "Small" -> "Small";
            case "Medium" -> "Medium";
            case "Large" -> "Large";
            default -> selectSize();
        };
    }

    public static List<String> selectFlavor() {

        //Add List for flavors
        List<String> flavors = new ArrayList<>();

        //Add boolean for drink flavors
        boolean drinkFlavors = true;

        //Add while loop to keep menu running
        while (drinkFlavors) {

            //Prompt user to select their drink flavor
            System.out.println("""
                    ===== Select Drink Flavor =====
                    Coca-Cola
                    Sprite
                    Dr Pepper
                    Fanta Orange
                    Root Beer
                    Exit""");

            //Save user input
            String flavor = input.nextLine();

            //Add switch case
            drinkFlavors = switch (flavor) {
                case "Coca-Cola" -> {
                    flavors.add("Coca-Cola");
                    yield false;
                }
                case "Sprite" -> {
                    flavors.add("Sprite");
                    yield false;
                }
                case "Dr Pepper" -> {
                    flavors.add("Dr Pepper");
                    yield false;
                }
                case "Fanta Orange" -> {
                    flavors.add("Fanta Orange");
                    yield false;
                }
                case "Root Beer" -> {
                    flavors.add("Root Beer");
                    yield false;
                }
                case "Exit" -> false;
                default -> drinkFlavors;
            };

        }

        return flavors;
    }
}
