package com.sriniit.stringarrayprogs;
public class ConvertStringCase {

    public static void main(String[] args) {

        String[] words = {"Java", "Python", "Code", "AI"};

        System.out.println("Strings converted to UPPERCASE:");
        for (int i = 0; i < words.length; i++) {
            System.out.println(words[i].toUpperCase());
        }

        System.out.println("\nStrings converted to lowercase:");
        for (int i = 0; i < words.length; i++) {
            System.out.println(words[i].toLowerCase());
        }
    }
}
