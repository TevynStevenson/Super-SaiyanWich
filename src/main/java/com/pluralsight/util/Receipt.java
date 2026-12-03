package com.pluralsight.util;

import com.pluralsight.models.Product;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class Receipt implements ReceiptWriter {

    //Used for the file name, so it contains no spaces or special characters
    private static final DateTimeFormatter FILE_TIME_FORMAT =
            DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");

    //Used for the date printed inside the receipt
    private static final DateTimeFormatter DISPLAY_TIME_FORMAT =
            DateTimeFormatter.ofPattern("MM/dd/yyyy hh:mm a");

    //Variables for the components of receipt
    private final String fileName;
    private final List<Product> orderItems;
    private final BigDecimal totalPrice;
    private final LocalDateTime createdAt;
    private final int customerId;

    //Constructor for receipt
    public Receipt(int customerId, List<Product> orderItems, BigDecimal totalPrice) {
        this.customerId = customerId;
        this.orderItems = orderItems;
        this.totalPrice = totalPrice;
        this.createdAt = LocalDateTime.now();
        this.fileName = "receipt-" + createdAt.format(FILE_TIME_FORMAT) + ".txt";
    }

    //Get file name
    public String getFileName() {
        return fileName;
    }

    //Build the text that will be written to the receipt file
    public String generateReceipt() {

        //Stringbuilder to design the receipt how I would like
        StringBuilder receipt = new StringBuilder();

        //.Append to add to the design
        receipt.append("""
                ====================================
                      SUPER SAIYAN-WICH RECEIPT
                ====================================
                """);

        receipt.append("Date: ")
                .append(createdAt.format(DISPLAY_TIME_FORMAT))
                .append("\n\n");

        receipt.append("Customer: ")
                .append(customerId)
                .append("\n\n");


        //Each product already knows how to display its own details
        for (Product item : orderItems) {
            receipt.append(item).append("\n");
        }

        //Append new lines
        //Generate receipt structure
        receipt.append("------------------------------------\n");
        receipt.append("ORDER TOTAL: $").append(totalPrice.setScale(2)).append("\n");
        receipt.append("====================================\n");

        return receipt.toString();
    }

    //Save the receipt text to a file
    //Must override from Receipt interface
    @Override
    public boolean saveReceipt() {

        //BufferedWriter/FileWriter
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            writer.write(generateReceipt());
            return true;
        } catch (IOException e) {
            System.out.println("Could not save the receipt: " + e.getMessage());
            return false;
        }
    }
}
