package com.pluralsight.ui;

import com.pluralsight.models.Product;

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
    }
}
