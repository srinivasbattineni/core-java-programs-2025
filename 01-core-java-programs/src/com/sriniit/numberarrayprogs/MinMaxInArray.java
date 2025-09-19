package com.sriniit.numberarrayprogs;
public class MinMaxInArray {

    public static void main(String[] args) {
        
        // Sample integer array
        int[] numbers = {45, 12, 67, 3, 89, 24, 56};

        int max = numbers[0];
        int min = numbers[0];

        // Loop through array
        for (int num : numbers) {
            if (num > max) {
                max = num;
            }
            if (num < min) {
                min = num;
            }
        }

        // Print results
        System.out.println("Largest number in array: " + max);
        System.out.println("Smallest number in array: " + min);
    }
}
