package com.sriniit.numberarrayprogs;
public class RemoveDuplicates {

    public static void main(String[] args) {
        
        int[] numbers = {10, 20, 10, 30, 40, 20, 50, 30};
        int n = numbers.length;

        // Array to store unique elements (max size n)
        int[] temp = new int[n];
        int uniqueCount = 0;

        // Loop through each element in original array
        for (int i = 0; i < n; i++) {
            boolean isDuplicate = false;

            // Check if numbers[i] is already in temp
            for (int j = 0; j < uniqueCount; j++) {
                if (numbers[i] == temp[j]) {
                    isDuplicate = true;
                    break;
                }
            }

            // If not duplicate, add to temp array
            if (!isDuplicate) {
                temp[uniqueCount] = numbers[i];
                uniqueCount++;
            }
        }

        // Print unique elements
        System.out.print("Array after removing duplicates: ");
        for (int i = 0; i < uniqueCount; i++) {
            System.out.print(temp[i] + " ");
        }
    }
}
