//	*Find the largest of three numbers.*
//Write a java program that takes three numbers as input and prints the largest one using an else-if ladder.

package com.sriniit.conditionalstatementprogs;
	
	import java.util.Scanner;

public class LargestOfThree {

    public static void main(String[] args) {

        // Step 1: Create a Scanner object to read input
        Scanner scanner = new Scanner(System.in);

        // Step 2: Ask the user to enter three numbers
        System.out.print("Enter the first number: ");
        int num1 = scanner.nextInt();

        System.out.print("Enter the second number: ");
        int num2 = scanner.nextInt();

        System.out.print("Enter the third number: ");
        int num3 = scanner.nextInt();

        // Step 3: Use else-if ladder to find the largest
        if (num1 >= num2 && num1 >= num3) {
            System.out.println("The largest number is: " + num1);
        } else if (num2 >= num1 && num2 >= num3) {
            System.out.println("The largest number is: " + num2);
        } else {
            System.out.println("The largest number is: " + num3);
        }

        // Step 4: Close the scanner
        scanner.close();
    }
}