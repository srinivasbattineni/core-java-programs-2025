package com.sriniit.numberarrayprogs;
public class MergeArrays {

    public static void main(String[] args) {
        
        int[] arr1 = {1, 3, 5, 7};
        int[] arr2 = {2, 4, 6, 8, 10};
        
        int[] merged = new int[arr1.length + arr2.length];
        
        // Copy elements of first array
        for (int i = 0; i < arr1.length; i++) {
            merged[i] = arr1[i];
        }
        
        // Copy elements of second array
        for (int i = 0; i < arr2.length; i++) {
            merged[arr1.length + i] = arr2[i];
        }
        
        // Print merged array
        System.out.print("Merged array: ");
        for (int num : merged) {
            System.out.print(num + " ");
        }
    }
}
