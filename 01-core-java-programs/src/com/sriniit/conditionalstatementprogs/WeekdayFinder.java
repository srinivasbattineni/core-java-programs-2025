//Weekday name finder.
//Write a program that takes a number (1–7) and prints the corresponding day of the week using a switch statement.

package com.sriniit.conditionalstatementprogs;
import java.util.Scanner;

public class WeekdayFinder {

    public static void main(String[] args) {

        // Step 1: Create Scanner object to take input
        Scanner scanner = new Scanner(System.in);

        // Step 2: Ask the user to enter a number between 1 and 7
        System.out.print("Enter a number (1 to 7): ");
        int day = scanner.nextInt();

        // Step 3: Use switch to print corresponding day
        switch (day) {
            case 1:
                System.out.println("Sunday");
                break;
            case 2:
                System.out.println("Monday");
                break;
            case 3:
                System.out.println("Tuesday");
                break;
            case 4:
                System.out.println("Wednesday");
                break;
            case 5:
                System.out.println("Thursday");
                break;
            case 6:
                System.out.println("Friday");
                break;
            case 7:
                System.out.println("Saturday");
                break;
            default:
                System.out.println("Invalid input! Please enter a number from 1 to 7.");
        }

        // Step 4: Close the scanner
        scanner.close();
    }
}