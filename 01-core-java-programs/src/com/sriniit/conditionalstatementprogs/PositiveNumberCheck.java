package com.sriniit.conditionalstatementprogs;

import java.util.Scanner;

public class PositiveNumberCheck {

    public static void main(String[] args) {

        // Step 1: Create Scanner object to read input
        Scanner scanner = new Scanner(System.in);

        // Step 2: Ask user to enter an integer
        System.out.print("Enter an integer: ");
        int number = scanner.nextInt();

        // Step 3: Check if the number is positive
        if (number > 0) {
            System.out.println("The number is positive.");
        }

       // Close the scanner
        scanner.close();
    }
}
