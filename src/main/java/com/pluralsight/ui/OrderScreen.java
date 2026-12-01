package com.pluralsight.ui;

import java.util.Scanner;

public class OrderScreen {

    //Add display Order method
    public static void displayOrder() {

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
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    //Add method for a sandwich
    //Go inside sandwich class
    public static void addSandwich() {
        System.out.println("Adding Sandwich...");
    }

    //Add method for a drink
    public static void addDrink() {
        System.out.println("Adding Drink...");
    }

    //Add method for chips
    public static void addChips() {
        System.out.println("Adding Chips...");
    }

    //Add method for checking out
    public static void checkout() {
        System.out.println("Checking out...");
    }

    //Add method to cancel the order
    public static void cancelOrder() {
        System.out.println("Order cancelled.");
    }
}

