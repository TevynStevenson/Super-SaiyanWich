package com.pluralsight.ui;

import com.pluralsight.SuperSaiyanWichApp;
import com.pluralsight.models.Product;

import java.math.BigDecimal;

import static com.pluralsight.ui.SandwichScreen.sc;

public class CheckoutScreen extends OrderScreen {

    public static void displayOrderDetails() {

        //An order with no items cannot be checked out
        if (orderItems.isEmpty()) {
            System.out.println("Your order is empty. Add something before checking out.");
            return;
        }

        System.out.println("""

                ====================================
                         CHECKOUT
                ====================================""");

        //Each item's toString displays its own details and price
        for (Product item : orderItems) {
            System.out.println(item);
        }

        //Display the combined total of every item
        displayTotalPrice();

        //Display checkout options
        System.out.println("""

                What would you like to do?
                1) Cancel Order""");

        //Save users input
        int choice = sc.nextInt();

        switch (choice) {
            case 1 -> cancelOrder();
            default -> {
                System.out.println("Invalid choice. Please try again.");
                displayOrderDetails();
            }
        }
    }

    //Add method for displaying the totalPrice
    public static BigDecimal displayTotalPrice() {

        //Initialize BigDecimal total variable
        BigDecimal total = BigDecimal.ZERO;

        //Add the price of every product in the order
        for (Product item : orderItems) {
            if (item.getPrice() != null) {
                total = total.add(item.getPrice());
            }
        }

        System.out.printf("ORDER TOTAL: $%s%n", total.setScale(2));

        return total;
    }

    //Add method for cancelling the order
    public static void cancelOrder() {

        //Discard the current order
        orderItems.clear();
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
