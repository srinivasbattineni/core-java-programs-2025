// Write a Java program to calculate the sum and average of all elements in an integer array.
package com.sriniit.numberarrayprogs;
public class SumAndAverage {

    public static void main(String[] args) {
        
        // Sample integer array
        int[] numbers = {10, 20, 30, 40, 50};

        int sum = 0;

        // Loop through array to calculate sum
        for (int num : numbers) {
            sum += num;
        }

        // Calculate average
        double average = (double) sum / numbers.length;

        // Print results
        System.out.println("Sum of array elements: " + sum);
        System.out.println("Average of array elements: " + average);
    }
}
