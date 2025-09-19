package com.sriniit.numberarrayprogs;
import java.util.Scanner;

public class SearchNumberInArray {

    public static void main(String[] args) {
        
        int[] numbers = {15, 22, 8, 19, 31, 7, 44};
        
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number to search: ");
        int target = scanner.nextInt();

        int index = -1;  // Default index if number not found

        // Search for the target number
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == target) {
                index = i;
                break;
            }
        }

        // Print result
        if (index != -1) {
            System.out.println(target + " found at index: " + index);
        } else {
            System.out.println(target + " not found in the array.");
        }

        scanner.close();
    }
}
