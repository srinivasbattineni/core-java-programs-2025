package com.sriniit.numberprogs;
import java.util.Scanner;

public class PalindromeChecker {

    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int originalNumber = scanner.nextInt();

        int reversed = 0;
        int temp = originalNumber;

        while (temp != 0) {
            int digit = temp % 10;
            reversed = reversed * 10 + digit;
            temp = temp / 10;
        }
        
        System.out.println(reversed);

//        if (originalNumber == reversed) {
//            System.out.println(originalNumber + " is a Palindrome…");
//        } else {
//            System.out.println(originalNumber + " is NOT a Palindrome");
//        }

        scanner.close();
    }
}
