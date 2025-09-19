package com.sriniit.stringarrayprogs;
public class SortStringArray {

    public static void main(String[] args) {

        // Declare and initialize the string array
        String[] names = {"Zara", "Bob", "Alice", "John", "Mike"};

        // Sort using simple bubble sort logic
        for (int i = 0; i < names.length - 1; i++) {
            for (int j = i + 1; j < names.length; j++) {
                // Compare strings lexicographically
                if (names[i].compareTo(names[j]) > 0) {
                    // Swap if names[i] > names[j]
                    String temp = names[i];
                    names[i] = names[j];
                    names[j] = temp;
                }
            }
        }

        // Print the sorted array
        System.out.println("Sorted names in alphabetical order:");
        for (String name : names) {
            System.out.println(name);
        }
    }
}
