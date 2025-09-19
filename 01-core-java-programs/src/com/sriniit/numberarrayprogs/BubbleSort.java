package com.sriniit.numberarrayprogs;
public class BubbleSort {

    public static void main(String[] args) {
        
        int[] numbers = {64, 34, 25, 12, 22, 11, 90};
        int n = numbers.length;

        // Bubble sort algorithm
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (numbers[j] > numbers[j + 1]) {
                    // Swap numbers[j] and numbers[j + 1]
                    int temp = numbers[j];
                    numbers[j] = numbers[j + 1];
                    numbers[j + 1] = temp;
                }
            }
        }

        // Print sorted array
        System.out.print("Sorted array in ascending order: ");
        for (int num : numbers) {
            System.out.print(num + " ");
        }
    }
}
