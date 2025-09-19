package com.sriniit.stringprogs;
import java.util.Scanner;

public class WordCounterBySpaces {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input string
        System.out.print("Enter a string: ");
        String input = scanner.nextLine().trim();

        int wordCount = 0;

        if (input.isEmpty()) {
            System.out.println("Number of words: 0");
        } else {
            for (int i = 0; i < input.length(); i++) {
                if (input.charAt(i) == ' ') {
                    wordCount++;
                }
            }
            // Words = number of spaces + 1
            System.out.println("Number of words: " + (wordCount + 1));
        }

        scanner.close();
    }
}
