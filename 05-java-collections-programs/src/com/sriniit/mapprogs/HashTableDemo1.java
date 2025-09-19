package com.sriniit.mapprogs;

import java.util.Hashtable;
import java.util.Enumeration;

public class HashTableDemo1 {
    public static void main(String[] args) {
        // 1. Create and populate the Hashtable
        Hashtable<Integer, String> ht = new Hashtable<>();
        ht.put(1, "One");
        ht.put(2, "Two");
        ht.put(3, "Three");
        ht.put(4, "Four");

        // 2. Get an Enumeration of values
        Enumeration<String> valuesEnum = ht.elements();

        // 3. Iterate and print each value
        System.out.println("Hashtable values via Enumeration:");
        while (valuesEnum.hasMoreElements()) {
            String value = valuesEnum.nextElement();
            System.out.println(value);
        }
    }
}
