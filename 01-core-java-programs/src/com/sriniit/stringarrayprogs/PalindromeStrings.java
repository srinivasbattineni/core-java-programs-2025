package com.sriniit.stringarrayprogs;
public class PalindromeStrings {

    public static void main(String[] args) {

        String[] words = {"madam", "racecar", "hello", "level", "java", "noon"};

        System.out.println("Palindrome strings in the array:");

        for (int i = 0; i < words.length; i++) {
            String original = words[i];
            String reversed = "";

            // Reverse the current word
            for (int j = original.length() - 1; j >= 0; j--) {
                reversed += original.charAt(j);
            }

            // Compare original and reversed strings
            if (original.equals(reversed)) {
                System.out.println(original);
            }
        }
    }
}
