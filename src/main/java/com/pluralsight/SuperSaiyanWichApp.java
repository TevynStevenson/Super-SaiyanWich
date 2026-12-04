package com.pluralsight;

import com.pluralsight.ui.HomeScreen;

public class SuperSaiyanWichApp {

    // Track whether the startup animation has already played
    private static boolean hasStarted = false;

    public static void main(String[] args) {

        //Start the menu
        start();
    }

    //Add start method to run the home screen menu
    public static void start() {

        // Only play the startup animation the first time the app starts
        if (!hasStarted) {
            ConsoleColors.showTitle();
            ConsoleColors.powerUp();
            hasStarted = true;
        }

        // Display the home screen menu
        HomeScreen.displayHomeMenu();
    }

    //Add exit method to close Super Saiyan-Wich
    public static void exit(){
        System.out.println("Thank you for visiting Super Saiyan-Wich");
        System.exit(0);
    }
}