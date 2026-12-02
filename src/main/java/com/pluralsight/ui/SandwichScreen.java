package com.pluralsight.ui;

import com.pluralsight.models.Toppings;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SandwichScreen {

    //Make scanner static so it can be shared across the entire class
    static Scanner sc = new Scanner(System.in);

    // Select Bread
    public static String selectBread() {

        //Prompt user to input bread selection
        System.out.println("""
                Select your bread:
                1) White
                2) Wheat
                3) Rye
                4) Wrap
                """);

        //Save user input
        int choice = sc.nextInt();

        //Add switch statement
        //Come back to*******
        return switch (choice) {
            case 1 -> "White";
            case 2 -> "Wheat";
            case 3 -> "Rye";
            case 4 -> "Wrap";
            default -> {
                System.out.println("Invalid selection.");
                yield selectBread();
            }
        };
    }

    // Select Size
    public static int selectSize() {

        //Prompt user to enter sandwich size
        System.out.println("""
                Select your sandwich size:
                1) 4 inch
                2) 8 inch
                3) 12 inch
                """);

        //Save users input
        int choice = sc.nextInt();

        //Add switch statement for choices
        //Come back to ****
        return switch (choice) {
            case 1 -> 4;
            case 2 -> 8;
            case 3 -> 12;
            default -> {
                System.out.println("Invalid selection.");
                yield selectSize();
            }
        };
    }

    // Select Meats
    public static List<String> selectMeat() {

        //Initialize List for Meats
        //List<String>meats
        List<String> meats = new ArrayList<>();

        //Initialize boolean statement
        boolean addingMeat = true;

        //Add while loop to run until finished
        while (addingMeat) {

            //Prompt user to enter meat selection
            System.out.println("""
                    Select your meat:
                    1) Steak
                    2) Ham
                    3) Salami
                    4) Roast Beef
                    5) Chicken
                    6) Bacon
                    0) Done
                    """);

            //Save users input
            int choice = sc.nextInt();

            //Add switch statements for user's selections
            switch (choice) {
                case 1:
                    meats.add("Steak");

                    //Prompt user to input if they want extra meat
                    System.out.println("Would you like extra? ");
                    sc.nextLine();

                    //Add if statement
                    if (sc.nextLine().equals("Yes"))
                        meats.add("Extra Steak");
                    break;
                case 2:
                    meats.add("Ham");

                    //Prompt user to input if they want extra Ham
                    System.out.println("Would you like extra? ");
                    sc.nextLine();
                    if (sc.nextLine().equals("Yes"))
                        meats.add("Extra Ham");
                    break;
                case 3:
                    meats.add("Salami");

                    //Prompt user to input if they want extra Salami
                    System.out.println("Would you like extra? ");
                    sc.nextLine();
                    if (sc.nextLine().equals("Yes"))
                        meats.add("Extra Salami");
                    break;
                case 4:
                    meats.add("Roast Beef");

                    //Prompt user to input if they want extra Roast Beef
                    System.out.println("Would you like extra? ");
                    sc.nextLine();
                    if (sc.nextLine().equals("Yes"))
                        meats.add("Extra Roast Beef");
                    break;
                case 5:
                    meats.add("Chicken");

                    //Prompt user to input if they want extra Chicken
                    System.out.println("Would you like extra? ");
                    sc.nextLine();
                    if (sc.nextLine().equals("Yes"))
                        meats.add("Extra Chicken");
                    break;
                case 6:
                    meats.add("Bacon");

                    //Prompt user to input if they want extra Bacon
                    System.out.println("Would you like extra? ");
                    sc.nextLine();
                    if (sc.nextLine().equals("Yes"))
                        meats.add("Extra Bacon");
                    break;
                case 0:
                    addingMeat = false;
                    break;
                default:
                    System.out.println("Invalid selection.");
            }
        }

        return meats;
    }

    // Select Cheese
    public static List<String> selectCheese() {

        //Initialize List for cheeses
        //List<String>cheeses
        List<String> cheeses = new ArrayList<>();

        //Initialize boolean statement
        boolean addingCheese = true;

        //Add while loop to keep menu running until finished
        while (addingCheese) {

            //Prompt user to input cheese selections
            System.out.println("""
                    Select your cheese:
                    1) American
                    2) Provolone
                    3) Cheddar
                    4) Swiss
                    5) PepperJack
                    0) Done
                    """);

            //Save users input
            int choice = sc.nextInt();

            //Add switch statement for different choices
            switch (choice) {
                case 1:
                    cheeses.add("American");

                    //Prompt user to input if they want extra American cheese
                    System.out.println("Would you like extra? ");
                    sc.nextLine();
                    if (sc.nextLine().equals("Yes"))
                        cheeses.add("Extra American");
                    break;
                case 2:
                    cheeses.add("Provolone");

                    //Prompt user to input if they want extra Provolone cheese
                    System.out.println("Would you like extra? ");
                    sc.nextLine();
                    if (sc.nextLine().equals("Yes"))
                        cheeses.add("Extra Provolone");
                    break;
                case 3:
                    cheeses.add("Cheddar");

                    //Prompt user to input if they want extra Cheddar cheese
                    System.out.println("Would you like extra? ");
                    sc.nextLine();
                    if (sc.nextLine().equals("Yes"))
                        cheeses.add("Extra Cheddar");
                    break;
                case 4:
                    cheeses.add("Swiss");

                    //Prompt user to input if they want extra Swiss cheese
                    System.out.println("Would you like extra? ");
                    sc.nextLine();
                    if (sc.nextLine().equals("Yes"))
                        cheeses.add("Extra Swiss");
                    break;
                case 5:
                    cheeses.add("PepperJack");

                    //Prompt user to input if they want extra PepperJack cheese
                    System.out.println("Would you like extra? ");
                    sc.nextLine();
                    if (sc.nextLine().equals("Yes"))
                        cheeses.add("Extra PepperJack");
                    break;
                case 0:
                    addingCheese = false;
                    break;
                default:
                    System.out.println("Invalid selection.");
            }
        }

        return cheeses;
    }

    // Select Regular Toppings
    public static List<Toppings> selectToppings() {

        // Initialize list for toppings
        List<Toppings> toppings = new ArrayList<>();

        boolean addingToppings = true;

        while (addingToppings) {

            System.out.println("""
                Select your toppings:
                1) Lettuce
                2) Peppers
                3) Onions
                4) Tomatoes
                5) Jalapenos
                6) Cucumbers
                7) Pickles
                8) Guacamole
                9) Mushrooms
                0) Done
                """);

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    toppings.add(new Toppings("Lettuce", new BigDecimal("0.00")));
                    break;

                case 2:
                    toppings.add(new Toppings("Peppers", new BigDecimal("0.00")));
                    break;

                case 3:
                    toppings.add(new Toppings("Onions", new BigDecimal("0.00")));
                    break;

                case 4:
                    toppings.add(new Toppings("Tomatoes", new BigDecimal("0.00")));
                    break;

                case 5:
                    toppings.add(new Toppings("Jalapenos", new BigDecimal("0.00")));
                    break;

                case 6:
                    toppings.add(new Toppings("Cucumbers", new BigDecimal("0.00")));
                    break;

                case 7:
                    toppings.add(new Toppings("Pickles", new BigDecimal("0.00")));
                    break;

                case 8:
                    toppings.add(new Toppings("Guacamole", new BigDecimal("0.00")));
                    break;

                case 9:
                    toppings.add(new Toppings("Mushrooms", new BigDecimal("0.00")));
                    break;

                case 0:
                    addingToppings = false;
                    break;

                default:
                    System.out.println("Invalid selection.");
            }
        }

        return toppings;
    }

    // Select Sauces
    public static List<String> selectSauces() {

        //Initialize List for sauces
        //List<String>sauces
        List<String> sauces = new ArrayList<>();

        //Initialize boolean statement
        boolean addingSauces = true;

        //Add while loop for sauces
        while (addingSauces) {

            //Prompt user to input sauce selections
            System.out.println("""
                    Select your sauces:
                    1) Mayo
                    2) Mustard
                    3) Ketchup
                    4) Ranch
                    5) Thousand Island
                    6) Vinaigrette
                    0) Done
                    """);

            //Save users input
            int choice = sc.nextInt();

            //Add switch statement for choices
            switch (choice) {
                case 1:
                    sauces.add("Mayo");
                    break;
                case 2:
                    sauces.add("Mustard");
                    break;
                case 3:
                    sauces.add("Ketchup");
                    break;
                case 4:
                    sauces.add("Ranch");
                    break;
                case 5:
                    sauces.add("Thousand Island");
                    break;
                case 6:
                    sauces.add("Vinaigrette");
                    break;
                case 0:
                    addingSauces = false;
                    break;
                default:
                    System.out.println("Invalid selection.");
            }
        }

        return sauces;
    }

    //Select sides
    public static List<String> selectSides() {

        //Initialize List for sides
        //List<String>
        List<String> sides = new ArrayList<>();

        //Add boolean
        boolean addingSides = true;

        //Add while loop to keep the side menu running
        while (addingSides) {

            //Prompt user to enter selection of sides
            System.out.println("""
                    Select your side:
                    --1 Per Order--
                    1) Au Jus
                    2) Sauce
                    3) Pasta Salad
                    4) Soup
                    5) Onion Rings
                    6) No Side""");

            //Save users input
            int choice = sc.nextInt();

            //Add switch statement for selection of choices
            switch (choice) {
                case 1:
                    sides.add("Au Jus");
                    addingSides = false;
                    break;
                case 2:
                    sides.add("Sauces");
                    addingSides = false;
                    break;
                case 3:
                    sides.add("Pasta");
                    addingSides = false;
                    break;
                case 4:
                    sides.add("Soup");
                    addingSides = false;
                    break;
                case 5:
                    sides.add("Onion Rings");
                    addingSides = false;
                    break;
                case 6:
                    System.out.println("No added sides");
                    addingSides = false;
                    break;
                case 0:
                    addingSides = false;
                    break;
                default:
                    System.out.println("Invalid selection.");
            }

        }
        return sides;
    }

    // Select Toasted
    public static boolean selectToasted() {

        //Prompt user to input if they want their sandwich toasted
        System.out.println("""
                Would you like your sandwich toasted?
                1) Yes
                2) No
                """);

        //Save users input
        int choice = sc.nextInt();

        //Add switch statement for choices
        //Come back to
        return switch (choice) {
            case 1 -> true;
            case 2 -> false;
            default -> {
                System.out.println("Invalid selection.");
                yield selectToasted();
            }
        };
    }

    //Add method for if the user wants to input another sandwich
    public static void anotherSandwich() {

        //Prompt user to input if they would like another sandwich
        System.out.println("Would you like to add another Sandwich?");
        String choice = sc.next();

        //Add if statement
        //If yes build new sandwich
        // select______;
        if (choice.equals("Yes")) {
            selectBread();
            selectSize();
            selectMeat();
            selectCheese();
            selectToppings();
            selectSauces();
            selectToasted();
        } else if (choice.equals("No")) {
            OrderScreen.displayOrder();
        }
    }
}