package com.sriniit.stringprogs;
import java.util.Scanner;

public class ReplaceSpacesManually {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input string
        System.out.print("Enter a string: ");
        String input = scanner.nextLine();

        // Use StringBuilder for efficient string manipulation
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);
            if (ch == ' ') {
                result.append('-');
            } else {
                result.append(ch);
            }
        }

        // Output the result
        System.out.println("Result: " + result.toString());

        scanner.close();
    }
}
