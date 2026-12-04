package com.pluralsight;

import java.math.BigDecimal;

public class ConsoleColors {

    // Console colors
    public static final String RESET = "\u001B[0m";
    public static final String YELLOW = "\u001B[33m";
    public static final String BRIGHT_YELLOW = "\u001B[93m";
    public static final String ORANGE = "\u001B[38;5;208m";
    public static final String RED = "\u001B[31m";
    public static final String BOLD = "\u001B[1m";

    // Display the application title
    public static void showTitle() {

        System.out.println(BRIGHT_YELLOW + BOLD);

        System.out.println("==========================================");
        System.out.println("          ⚡ SUPER SAIYAN ⚡");
        System.out.println("           SANDWICH-WICH");
        System.out.println("==========================================");

        System.out.println(RESET);
    }

    // Display a golden power-up animation
    public static void powerUp() {

        String[] frames = {
                "             *",
                "          * ⚡ *",
                "        * ⚡ ⚡ *",
                "      ⚡ ⚡ ⚡ ⚡ ⚡",
                "    ⚡ ⚡ ⚡ ⚡ ⚡ ⚡ ⚡",
                "       SUPER SAIYAN!",
                "       POWER LEVEL MAX!"
        };

        try {

            for (String frame : frames) {

                System.out.println(BRIGHT_YELLOW + BOLD + frame + RESET);

                Thread.sleep(350);
            }

            System.out.println();

            System.out.println(BRIGHT_YELLOW +
                    "YOUR APPETITE IS POWERING UP!" + RESET);

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();
        }
    }

    // Display a decorative lightning border
    public static void lightningBorder() {

        System.out.println(BRIGHT_YELLOW +
                "⚡======================================⚡" +
                RESET);
    }

    // Display a message in glowing yellow
    public static void yellowMessage(String message) {

        System.out.println(BRIGHT_YELLOW + BOLD +
                message + RESET);
    }

    // Display a message in orange
    public static void orangeMessage(String message) {

        System.out.println(ORANGE + BOLD +
                message + RESET);
    }

    // Display a message in red
    public static void redMessage(String message) {

        System.out.println(RED + BOLD +
                message + RESET);
    }

    // Display the Super Saiyan transformation message
    public static void transformation() {

        lightningBorder();

        yellowMessage("⚡ TRANSFORMATION COMPLETE! ⚡");
        yellowMessage("YOUR ORDER HAS REACHED ITS FINAL FORM!");

        lightningBorder();
    }

    public static void displayPowerLevel(BigDecimal total) {

        // Convert the order total into a fun power level
        BigDecimal powerLevel = total.multiply(new BigDecimal("1000"));

        // Display the power level screen
        lightningBorder();

        yellowMessage("       ⚡ FINAL POWER LEVEL ⚡");

        System.out.println();

        System.out.println(
                BRIGHT_YELLOW + BOLD +
                        "       YOUR POWER LEVEL: " +
                        powerLevel.setScale(0, java.math.RoundingMode.HALF_UP)
                        + RESET
        );

        System.out.println();

        transformation();

        lightningBorder();
    }
}
