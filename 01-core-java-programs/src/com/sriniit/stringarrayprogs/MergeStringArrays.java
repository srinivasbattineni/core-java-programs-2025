package com.sriniit.stringarrayprogs;
public class MergeStringArrays {

    public static void main(String[] args) {

        String[] array1 = {"Java", "Python", "C++"};
        String[] array2 = {"Ruby", "Go", "JavaScript"};

        int mergedLength = array1.length + array2.length;
        String[] mergedArray = new String[mergedLength];

        // Copy elements from array1
        for (int i = 0; i < array1.length; i++) {
            mergedArray[i] = array1[i];
        }

        // Copy elements from array2
        for (int i = 0; i < array2.length; i++) {
            mergedArray[array1.length + i] = array2[i];
        }

        // Display merged array
        System.out.println("Merged String Array:");
        for (String str : mergedArray) {
            System.out.println(str);
        }
    }
}
