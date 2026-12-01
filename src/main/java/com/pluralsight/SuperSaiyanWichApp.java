package com.pluralsight;

import com.pluralsight.ui.HomeScreen;

public class SuperSaiyanWichApp {
    public static void main(String[] args) {

        //Start the menu
        start();
    }

    //Add start method to run the home screen menu
    public static void start(){
        HomeScreen.displayHomeMenu();
    }

    //Add exit method to close Super Saiyan-Wich
    public static void exit(){
        System.out.println("Thank you for visiting Super Saiyan-Wich");
        System.exit(0);
    }
}
