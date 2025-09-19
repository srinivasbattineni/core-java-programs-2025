package com.sriniit.stringarrayprogs;
public class LongestStringInArray {

    public static void main(String[] args) {

        // Declare and initialize the string array
        String[] words = {"Java", "Programming", "Language", "Code", "AI"};

        String longest = words[0];  // Assume first is longest initially

        for (int i = 1; i < words.length; i++) {
            if (words[i].length() > longest.length()) {
                longest = words[i];
            }
        }

        System.out.println("The string with the maximum length is: " + longest);
        System.out.println("Length: " + longest.length());
    }
}
