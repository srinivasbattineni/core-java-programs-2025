//Java Program: Check Even or Odd
package com.sriniit.numberprogs;
import java.util.Scanner;

public class EvenOddChecker {

    public static void main(String[] args) {
        
        // Create Scanner object to take input
        Scanner scanner = new Scanner(System.in);

        // Ask user to enter a number
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        // Check if the number is even or odd
        if (number % 2 == 0) {
            System.out.println(number + " is Even.");
        } else {
            System.out.println(number + " is Odd.");
        }

        scanner.close();
    }
}
