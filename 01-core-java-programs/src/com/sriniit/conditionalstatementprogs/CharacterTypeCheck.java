//Write a program that takes a single character input and checks whether it is an uppercase letter, 
//lowercase letter, digit, or special character.
package com.sriniit.conditionalstatementprogs;
import java.util.Scanner;

public class CharacterTypeCheck {

    public static void main(String[] args) {

        // Step 1: Create Scanner object
        Scanner scanner = new Scanner(System.in);

        // Step 2: Ask user to enter a single character
        System.out.print("Enter a single character: ");
        char ch = scanner.next().charAt(0);

        // Step 3: Check the type of character
        if (ch >= 'A' && ch <= 'Z') {
            System.out.println("It is an uppercase letter.");
        } else if (ch >= 'a' && ch <= 'z') {
            System.out.println("It is a lowercase letter.");
        } else if (ch >= '0' && ch <= '9') {
            System.out.println("It is a digit.");
        } else {
            System.out.println("It is a special character.");
        }

        // Step 4: Close the scanner
        scanner.close();
    }
}