package com.sriniit.stringarrayprogs;
public class TotalCharactersInArray {

    public static void main(String[] args) {

        // Declare and initialize the string array
        String[] names = {"Alice", "Bob", "Charlie", "David", "Eva"};

        int totalCharacters = 0;

        // Loop through each string and add its length to total
        for (int i = 0; i < names.length; i++) {
            totalCharacters += names[i].length();
        }

        System.out.println("Total number of characters in the array: " + totalCharacters);
    }
}
