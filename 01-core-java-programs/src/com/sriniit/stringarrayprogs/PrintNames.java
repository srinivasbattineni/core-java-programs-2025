//Java Program: Store and Print 5 Names Using a Loop
package com.sriniit.stringarrayprogs;
public class PrintNames {

    public static void main(String[] args) {
        
        // Declare and initialize a String array with 5 names
        String[] names = { "Alice", "Bob", "Charlie", "Diana", "Ethan" };

        // Use a for loop to print each name
        System.out.println("List of Names:");
        for (int i = 0; i < names.length; i++) {
            System.out.println(names[i]);
        }
    }
}
