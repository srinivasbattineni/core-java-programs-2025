package com.sriniit.numberarrayprogs;
public class EvenOddCount {

    public static void main(String[] args) {
        
        // Sample integer array
        int[] numbers = {12, 7, 9, 14, 5, 8, 10, 3};

        int evenCount = 0;
        int oddCount = 0;

        // Loop through array to count even and odd numbers
        for (int num : numbers) {
            if (num % 2 == 0) {
                evenCount++;
            } else {
                oddCount++;
            }
        }

        // Print results
        System.out.println("Number of even numbers: " + evenCount);
        System.out.println("Number of odd numbers: " + oddCount);
    }
}
