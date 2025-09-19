//Write a program that takes an integer and determines whether it's even or odd using an if-else statement.

//Check voting eligibility.
//Write a program that takes age as input and checks if a person is eligible to vote (age >= 18).

/* Else-If Ladder
Take marks (0–100) as input and print the grade based on the following criteria:

90–100: A

80–89: B

70–79: C

60–69: D

Below 60: F

*/
package com.sriniit.conditionalstatementprogs;
import java.util.Scanner;

public class GradeCalculator {

    public static void main(String[] args) {

        // Step 1: Create a Scanner object to take input
        Scanner scanner = new Scanner(System.in);

        // Step 2: Ask the user to enter marks
        System.out.print("Enter your marks (0–100): ");
        int marks = scanner.nextInt();

        // Step 3: Check grade using else-if ladder
        if (marks >= 90 && marks <= 100) {
            System.out.println("Grade: A");
        } else if (marks >= 80 && marks < 90) {
            System.out.println("Grade: B");
        } else if (marks >= 70 && marks < 80) {
            System.out.println("Grade: C");
        } else if (marks >= 60 && marks < 70) {
            System.out.println("Grade: D");
        } else if (marks >= 0 && marks < 60) {
            System.out.println("Grade: F");
        } else {
            System.out.println("Invalid input! Please enter marks between 0 and 100.");
        }

        // Step 4: Close the scanner
        scanner.close();
    }
}
