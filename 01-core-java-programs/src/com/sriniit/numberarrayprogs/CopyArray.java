package com.sriniit.numberarrayprogs;
public class CopyArray {

    public static void main(String[] args) {
        
        int[] source = {5, 10, 15, 20, 25};
        int[] destination = new int[source.length];  // Create new array of same size

        // Copy elements one by one
        for (int i = 0; i < source.length; i++) {
            destination[i] = source[i];
        }

        // Print destination array
        System.out.print("Copied array elements: ");
        for (int num : destination) {
            System.out.print(num + " ");
        }
    }
}
