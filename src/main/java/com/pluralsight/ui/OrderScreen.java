package com.pluralsight.ui;

import com.pluralsight.SuperSaiyanWichApp;
import com.pluralsight.models.Chips;
import com.pluralsight.models.Drink;
import com.pluralsight.models.Order;
import com.pluralsight.models.Sandwich;
import com.pluralsight.models.Toppings;
import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

public class OrderScreen {

    // Holds every product the customer adds to the current order
    protected static Order currentOrder;

    //Add method to display current order
    public static void displayOrder() {
        displayOrder(currentOrder);
    }

    //Add display Order method
    public static void displayOrder(Order order) {


        //Save the order so all methods can use it
        currentOrder = order;

        //Initialize scanner
        Scanner sc = new Scanner(System.in);

        //Initialize orderRunning variable
        boolean orderRunning = true;

        //Initialize while loop to keep orderRunning menu open until exited
        while (orderRunning) {

            //Prompt user for New Order input
            System.out.println("""
                    
                    ===== New Order =====
                    
                    What would you like to do?
                    1) Add Sandwich
                    2) Add Drink
                    3) Add Chips
                    4) Checkout
                    0) Cancel Order
                    """);

            //Save users input
            int choice = sc.nextInt();

            //Add switch statement for users inputted choice
            //1 = addSandwich, 2 = addDrink, 3 = addChips,4 = checkout, 0 = exit, default
            switch (choice) {

                case 1:
                    addSandwich();
                    break;

                case 2:
                    addDrink();
                    break;

                case 3:
                    addChips();
                    break;

                case 4:
                    checkout();
                    orderRunning = false;
                    break;

                case 0:
                    cancelOrder();
                    orderRunning = false;

                    // Ask if customer wants to exit the application
                    System.out.println("""
                            Would you like to exit the Super Saiyan-Wich App?
                            1) Yes
                            2) No""");

                    //Save users input
                    int answer = sc.nextInt();

                    //Add if statement for if the user wants to exit completely
                    if (answer == 1) {
                        SuperSaiyanWichApp.exit();
                    } else if (answer == 2) {
                        SuperSaiyanWichApp.start();
                    }

                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    //Add method for a sandwich
    //Go inside sandwich class
    public static void addSandwich() {

        boolean addingSandwiches = true;

        while (addingSandwiches) {

            //Select bread method
            //Initialize bread variable to add to the sandwich
            String bread = SandwichScreen.selectBread();

            //Initialize size variable to add to the sandwich
            int size = SandwichScreen.selectSize();

            //Initialize meats variable to add to the sandwich
            List<String> meats = SandwichScreen.selectMeat();

            //Initialize cheeses variable to add to the sandwich
            List<String> cheeses = SandwichScreen.selectCheese();

            //Initialize toppings variable to add to the sandwich
            List<Toppings> toppings = SandwichScreen.selectToppings();

            //Initialize sauces variable to add to the sandwich
            List<String> sauces = SandwichScreen.selectSauces();

            //Initialize sides variables to add to the sandwich
            List<String> sides = SandwichScreen.selectSides();

            //Initialize if the sandwich was toasted, add to the sandwich
            boolean toasted = SandwichScreen.selectToasted();

            // Create Sandwich
            Sandwich userSandwich = new Sandwich(
                    bread,
                    size,
                    meats,
                    cheeses,
                    toppings,
                    sauces,
                    sides,
                    BigDecimal.ZERO,
                    toasted
            );

            //Calculate the total price
            BigDecimal sandwichTotal = userSandwich.calculateTotalPrice();
            userSandwich.setTotalPrice(sandwichTotal);

            //Keep the inherited Product price in sync so checkout can total the order
            userSandwich.setPrice(sandwichTotal);

            //Add the sandwich to the current order
            currentOrder.addItem(userSandwich);

            //Print out the user sandwich
            System.out.println(userSandwich);

            //Ask user if they want another sandwich
            addingSandwiches = SandwichScreen.anotherSandwich();
        }

    }

    //Add method for a drink
    public static void addDrink() {
        String size = DrinkScreen.selectSize();

        List<String> flavor = DrinkScreen.selectFlavor();

        Drink drink = new Drink(BigDecimal.ZERO, size, flavor);

        //Calculate the drink price
        drink.setPrice(drink.calculateDrinkPrice());

        //Add the drink to the order
        currentOrder.addItem(drink);

        System.out.println(drink);
    }

    //Add method for chips
    public static void addChips() {

        // Get chip selection
        String chips = ChipScreen.selectChips();

        // Initialize chip price
        BigDecimal chipPrice = BigDecimal.ZERO;

        // Check if customer selected chips
        if (!chips.equals("No Chips")) {
            chipPrice = new BigDecimal("1.50");
        }

        // Create new Chips object
        Chips userChips = new Chips(chips, chipPrice);

        //Add the chips to the order
        currentOrder.addItem(userChips);

        // Display chips
        System.out.println(userChips);
    }

    //Add method for checking out
    public static void checkout() {
        CheckoutScreen.displayOrderDetails();
    }

    //Add method to cancel the order
    public static void cancelOrder() {
        if (currentOrder != null) {
            currentOrder.getOrderItems().clear();
        }
        System.out.println("Order cancelled.");

    }
}

