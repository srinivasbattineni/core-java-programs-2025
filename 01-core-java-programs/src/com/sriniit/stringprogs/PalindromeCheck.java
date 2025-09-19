package com.sriniit.stringprogs;
public class PalindromeCheck {

    public static void main(String[] args) {
        String str = "madam";
        String reversed = "";

        // Reverse the string manually without using built-in reverse methods
        for (int i = str.length() - 1; i >= 0; i--) {
            reversed += str.charAt(i);
        }

        // Check if original string and reversed string are equal
        if (str.equals(reversed)) {
            System.out.println(str + " is a palindrome.");
        } else {
            System.out.println(str + " is not a palindrome.");
        }
    }
}
