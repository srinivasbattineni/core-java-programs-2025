//Month days calculator.
//Write a program that takes a month number (1–12) and prints the number of days in that month
package com.sriniit.conditionalstatementprogs;


import java.util.Scanner;

public class MonthDaysCalculator {

    public static void main(String[] args) {

        // Step 1: Create a Scanner object to take user input
        Scanner scanner = new Scanner(System.in);

        // Step 2: Ask user to enter the month number
        System.out.print("Enter month number (1–12): ");
        int month = scanner.nextInt();

        // Step 3: Use switch statement to determine days
        switch (month) {
            case 1:  // January
            case 3:  // March
            case 5:  // May
            case 7:  // July
            case 8:  // August
            case 10: // October
            case 12: // December
                System.out.println("This month has 31 days.");
                break;

            case 4:  // April
            case 6:  // June
            case 9:  // September
            case 11: // November
                System.out.println("This month has 30 days.");
                break;

            case 2:  // February
                System.out.println("This month has 28 or 29 days (depending on leap year).");
                break;

            default:
                System.out.println("Invalid month! Please enter a number between 1 and 12.");
        }

        // Step 4: Close the scanner
        scanner.close();
    }
}