//Write a program that compares two numbers using relational operators and prints whether the first is greater, smaller, or equal to the second.
package com.sriniit.operatorsprogs;
import java.util.Scanner;

public class RelationalOperators {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int x = sc.nextInt();

        System.out.print("Enter second number: ");
        int y = sc.nextInt();

        if (x > y) {
            System.out.println("First number is greater than the second.");
        } else if (x < y) {
            System.out.println("First number is smaller than the second.");
        } else {
            System.out.println("Both numbers are equal.");
        }

        sc.close();
    }
}
