package com.pluralsight.ui;

import com.pluralsight.SuperSaiyanWichApp;
import com.pluralsight.models.Customer;
import com.pluralsight.models.Order;

import java.util.Scanner;

public class HomeScreen {
    public static void main(String[] args) {
        displayHomeMenu();
    }

    //Add method to display the homescreen
    public static void displayHomeMenu() {
        //Import scanner
        Scanner sc = new Scanner(System.in);

        try {
            //Add while loop to keep app running
            boolean appRunning = true;

            //Add while loop to keep app running unless exited
            while (appRunning) {
                //Get user to input what they would like to do
                System.out.println("Welcome to the Super Saiyan-Wich App");
                Thread.sleep(500);
                System.out.println("""
                        Which would you like to do?:
                        1) New Order
                        2) Exit""");

                //Save user input
                int choice = sc.nextInt();

                //Add switch statement for 1 or 2
                //1 = CreateNewOrder, 2 = Exit
                switch (choice) {
                    case 1:
                        createNewOrder();
                        break;
                    case 2:
                        appRunning = false;
                        SuperSaiyanWichApp.exit();
                        break;
                    default:
                        System.out.println("Invalid choice");

                }
            }
        } catch (Exception e) {
            System.out.println("Something went wrong" + " " + e.getMessage());
        }
    }

    //Add method for new order
    //Will need to make OrderScreen in order to run
    public static void createNewOrder() {

        //Create a new customer
        Customer customer = new Customer();

        //Create a new order
        Order order = customer.placeOrder();

        //Display the order screen
        OrderScreen.displayOrder(order);

    }
}
