package com.pluralsight.ui;

import com.pluralsight.SuperSaiyanWichApp;
import com.pluralsight.models.Product;
import com.pluralsight.util.Receipt;
import com.pluralsight.ConsoleColors;

import java.math.BigDecimal;

import static com.pluralsight.ui.SandwichScreen.sc;

public class CheckoutScreen extends OrderScreen {

    public static void displayOrderDetails() {

        //An order with no items cannot be checked out
        if (currentOrder == null || currentOrder.getOrderItems().isEmpty()) {
            System.out.println("Your order is empty. Add something before checking out");
            return;
        }

        System.out.println("""
                
                ====================================
                         CHECKOUT
                ====================================""");

        //Each item's toString displays its own details and price
        for (Product item : currentOrder.getOrderItems()) {
            System.out.println(item);
        }

        //Display the combined total of every item
        displayTotalPrice();

        //Display checkout options
        System.out.println("""
                
                What would you like to do?
                1) Confirm Order
                2) Cancel Order""");

        //Save users input
        int choice = sc.nextInt();

        switch (choice) {
            case 1 -> confirmOrder();
            case 2 -> cancelOrder();
            default -> {
                System.out.println("Invalid choice. Please try again.");
                displayOrderDetails();
            }
        }
    }

    // Add method for displaying the total price and power level
    public static BigDecimal displayTotalPrice() {

        // Calculate the total price of all products
        BigDecimal total = currentOrder.calculateTotal();

        // Display the actual order total
        System.out.printf("ORDER TOTAL: $%s%n", total.setScale(2));

        // Display the Super Saiyan power level
        ConsoleColors.displayPowerLevel(total);

        // Return the actual order total
        return total;
    }

    //Add method for confirming the order and saving a receipt
    public static void confirmOrder() {

        //Initialize variable for total
        BigDecimal total = currentOrder.calculateTotal();

        // Create the receipt
        Receipt receipt = new Receipt(
                currentOrder.getCustomer().getCustomerId(),
                currentOrder.getOrderItems(),
                total
        );

        //Save the receipt to receipt file
        boolean saved = receipt.saveReceipt();

        //Add if statement for if the receipt can't be saved
        //Add message saying order wasn't confirmed
        if (!saved) {
            System.out.println("Order was not confirmed because the receipt could not be saved.");
            return;
        }

        //Print confirm message
        System.out.println("Order confirmed.");
        System.out.println("Receipt saved to: " + receipt.getFileName());

        //The order is complete. Return to the home screen
        currentOrder.getOrderItems().clear();
        SuperSaiyanWichApp.start();
    }

    //Add method for cancelling the order
    public static void cancelOrder() {

        //Discard the current order
        currentOrder.getOrderItems().clear();
        System.out.println("Order cancelled.");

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
        } else {
            System.out.println("Invalid choice.");
            cancelOrder();
        }
    }
}
