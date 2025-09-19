package com.sriniit.stringprogs;
import java.util.Scanner;

public class ReverseStringWithoutMethods {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Read input
        System.out.print("Enter a string: ");
        String input = scanner.nextLine();

        // Reverse using basic loop and StringBuilder (no arrays or string methods used to extract characters)
        StringBuilder reversed = new StringBuilder();
        for (int i = 0; ; i++) {
            try {
                char c = input.charAt(i); // using only charAt, no array or splitting
                reversed.insert(0, c);    // prepending character to reverse
            } catch (Exception e) {
                break; // when index out of bounds
            }
        }

        System.out.println("Reversed string: " + reversed.toString());
    }
}
