package com.sriniit.stringarrayprogs;
public class DuplicateStrings {

    public static void main(String[] args) {

        String[] words = {"Java", "Python", "C++", "Java", "C", "Python", "Go"};

        System.out.println("Duplicate strings in the array:");

        // Use nested loops to compare each string with the others
        for (int i = 0; i < words.length; i++) {
            for (int j = i + 1; j < words.length; j++) {
                if (words[i].equals(words[j])) {
                    System.out.println(words[i]);
                    break; // Avoid printing the same duplicate multiple times
                }
            }
        }
    }
}
