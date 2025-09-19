package com.sriniit.stringprogs;
public class StringToCharArrayDemo {

    public static void main(String[] args) {
        
        // Step 1: Declare and initialize the string
        String s1 = "java";

        // Step 2: Convert the string into a character array
        char[] arr = s1.toCharArray();

        // Step 3: Print the character array
        System.out.println("Characters in the string:");
        
        for(int i=0;i<arr.length;i++) {
        	System.out.print(arr[i]+" ");
        }
        System.out.println();
        for (char ch : arr) {
            System.out.println(ch);
        }
    }
}
