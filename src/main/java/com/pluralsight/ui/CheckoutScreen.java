package com.pluralsight.ui;

import com.pluralsight.models.Product;

import java.math.BigDecimal;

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
}
