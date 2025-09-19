//java Program: Find Largest Digit in a Number
package com.sriniit.numberprogs;
import java.util.Scanner;

public class LargestDigitFinder {

    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        int maxDigit = 0;
        int temp = number;

        while (temp != 0) {
            int digit = temp % 10;  // extract last digit
            if (digit > maxDigit) {
                maxDigit = digit;
            }
            temp = temp / 10;  // remove last digit
        }

        System.out.println("Largest digit in " + number + " is: " + maxDigit);

        scanner.close();
    }
}
