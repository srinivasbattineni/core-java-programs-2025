package com.sriniit.numberarrayprogs;
public class SecondLargestNumber {

    public static void main(String[] args) {
        
        int[] numbers = {45, 12, 67, 3, 89, 24, 56};
        
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int num : numbers) {
            if (num > largest) {
                secondLargest = largest;
                largest = num;
            } else if (num > secondLargest && num != largest) {
                secondLargest = num;
            }
        }

        if (secondLargest == Integer.MIN_VALUE) {
            System.out.println("There is no second largest number.");
        } else {
            System.out.println("Second largest number is: " + secondLargest);
        }
    }
}
