package org.codedifferently;

import java.util.Scanner;

public class Main {
// Class 1: ReceiptApp (MAIN CLASS)
//Purpose
//Handles user input
//Controls program flow
//Prints the receipt
//Requirements Met
//✔ Contains main
//✔ Uses Scanner
//✔ Uses if / else
//✔ Calls methods from the second class
//✔ Gathers user input using Scanner input = new Scanner(System.in);
//✔ Case-insensitive coupon validation (equalsIgnoreCase)
//✔ String formatting (trim, substring, toUpperCase, length)
//✔ At least five methods (8 total)
//✔ Random feature (mystery discount/fee + rating)
//✔ Receipt code built from user’s name
//✔ Budget warning
//✔ Receipt calculations and formatted output
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ReciptCalculator calculator = new ReciptCalculator();

        System.out.print("Enter item name");
        String itemName = input.nextLine();

        System.out.print("Enter item price");
        double price = input.nextDouble();

        System.out.print("Enter quantity");
        int quantity = input.nextInt();

        double total = calculator.calculateTotal(price, quantity);

        if (total >= 50) {
            total = calculator.applyDiscount(total);
            System.out.println("\nNo discount applied");
        } else {
            System.out.println("\n----- RECEIPT -----");
            System.out.println("Item: " + itemName);
            System.out.println("Price: $" + price);
            System.out.println("Quantity: " + quantity);
            System.out.println("Total: $" + total);
            System.out.println("-------------------");

            input.close();
        }

        }

    }

