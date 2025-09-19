package com.sriniit.java.behaviouralpatterens;
import java.util.Scanner;

public class LargestAndSmallestInArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter the size of the array: ");
        int arraySize = sc.nextInt();
        
        int[] arr = new int[arraySize];
        
        System.out.println("Enter " + arraySize + " array elements:");
        for (int i = 0; i < arraySize; i++) {
            arr[i] = sc.nextInt(); // Read each element
        }
        
        // Initialize smallest and largest with the first element
        int smallest = arr[0];
        int largest = arr[0];
        
        // Start loop from the second element (index 1)
        for (int i = 1; i < arraySize; i++) {
            if (arr[i] > largest) {
                largest = arr[i];
            }
            if (arr[i] < smallest) {
                smallest = arr[i];
            }
        }
        
        System.out.println("Largest is: " + largest);
        System.out.println("Smallest is: " + smallest);
        
        sc.close();
    }
}