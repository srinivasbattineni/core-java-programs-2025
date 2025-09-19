package com.sriniit.stringarrayprogs;
import java.util.Scanner;

public class SearchNameInArray {

    public static void main(String[] args) {
        
        // Declare and initialize the string array
        String[] names = { "Alice", "Bob", "Charlie", "Diana", "Ethan" };
        
        // Take input from the user
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the name to search: ");
        String searchName = scanner.nextLine();

        // Flag to check if name is found
        boolean found = false;

        // Loop through the array to search for the name
        for (int i = 0; i < names.length; i++) {
            if (names[i].equalsIgnoreCase(searchName)) {
                System.out.println("Name found at position: " + (i + 1));
                found = true;
                break;
            }
        }

        // If name not found
        if (!found) {
            System.out.println("Name not found in the array.");
        }

        scanner.close();
    }
}
