package com.sriniit.stringarrayprogs;
public class ReverseEachStringInArray {

    public static void main(String[] args) {

        String[] words = {"Java", "Python", "Code", "AI"};

        System.out.println("Reversed strings in the array:");

        for (int i = 0; i < words.length; i++) {
            String original = words[i];
            String reversed = "";

            for (int j = original.length() - 1; j >= 0; j--) {
                reversed += original.charAt(j);
            }

            System.out.println(original + " --> " + reversed);
        }
    }
}
