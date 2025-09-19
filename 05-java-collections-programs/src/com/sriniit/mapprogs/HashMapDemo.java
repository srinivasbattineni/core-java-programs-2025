package com.sriniit.mapprogs;
import java.util.HashMap;
import java.util.Map;

public class HashMapDemo {

    public static void main(String[] args) {

        // Creating a HashMap
        Map<Integer, String> studentMap = new HashMap<>();

        // Adding key-value pairs
        studentMap.put(101, "Ravi");
        studentMap.put(102, "Anjali");
        studentMap.put(103, "Kiran");
        studentMap.put(104, "Sneha");

        // Printing entire map
        System.out.println("Student Map: " + studentMap);

        // Accessing value using key
        System.out.println("Student with ID 102: " + studentMap.get(102));

        // Iterating entries
        System.out.println("\nIterating entries:");
        for (Map.Entry<Integer, String> entry : studentMap.entrySet()) {
            System.out.println("ID: " + entry.getKey() + ", Name: " + entry.getValue());
        }

        // Printing only keys
        System.out.println("\nPrinting only keys:");
        for (Integer key : studentMap.keySet()) {
            System.out.println("Key: " + key);
        }

        // Printing only values
        System.out.println("\nPrinting only values:");
        for (String value : studentMap.values()) {
            System.out.println("Value: " + value);
        }

        // Checking if a key exists
        if (studentMap.containsKey(103)) {
            System.out.println("\nKey 103 exists in the map.");
        }

        // Removing an entry
        studentMap.remove(101);
        System.out.println("\nMap after removing ID 101: " + studentMap);
    }
}
