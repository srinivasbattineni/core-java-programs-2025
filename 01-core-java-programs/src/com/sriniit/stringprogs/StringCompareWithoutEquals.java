package com.sriniit.stringprogs;
public class StringCompareWithoutEquals {

    public static void main(String[] args) {
        String str1 = "Hello";
        String str2 = "Hello";

        boolean areEqual = true;

        // First check if lengths are the same
        if (str1.length() != str2.length()) {
            areEqual = false;
        } else {
            // Compare characters one by one
            for (int i = 0; i < str1.length(); i++) {
                if (str1.charAt(i) != str2.charAt(i)) {
                    areEqual = false;
                    break;
                }
            }
        }

        if (areEqual) {
            System.out.println("Strings are equal.");
        } else {
            System.out.println("Strings are NOT equal.");
        }
    }
}
