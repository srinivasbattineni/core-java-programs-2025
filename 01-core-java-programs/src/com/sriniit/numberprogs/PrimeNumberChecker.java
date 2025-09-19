package com.sriniit.numberprogs;

import java.util.Scanner;
public class PrimeNumberChecker {

    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = scanner.nextInt();
        boolean isPrime = true;
        int sqrt=(int) Math.sqrt(num);

        // Handle edge cases
        if (num <= 1) {
            isPrime = false;
        } else {
            // Check divisibility from 2 to sqrt(num)
            for (int i = 2; i <= sqrt; i++) {
                if (num % i == 0) {
                    isPrime = false;
                    break;
                }
            }
        }

        // Output result
        if (isPrime) {
            System.out.println(num + " is a Prime Number ✅");
        } else {
            System.out.println(num + " is NOT a Prime Number ❌");
        }

        scanner.close();
    }
}
