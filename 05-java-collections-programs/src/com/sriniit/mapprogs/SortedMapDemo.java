package com.sriniit.mapprogs;
import java.util.SortedMap;
import java.util.TreeMap;

public class SortedMapDemo {

    public static void main(String[] args) {

        // Creating a SortedMap using TreeMap
        SortedMap<Integer, String> employeeMap = new TreeMap<>();

        // Adding key-value pairs
        employeeMap.put(103, "Ravi");
        employeeMap.put(101, "Anjali");
        employeeMap.put(105, "Sneha");
        employeeMap.put(102, "Kiran");

        // SortedMap maintains keys in sorted order
        System.out.println("Sorted Employee Map (by ID):");
        for (Integer key : employeeMap.keySet()) {
            System.out.println("ID: " + key + ", Name: " + employeeMap.get(key));
        }

        // Accessing specific parts of the map
        System.out.println("\nFirst key: " + employeeMap.firstKey());
        System.out.println("Last key: " + employeeMap.lastKey());

        System.out.println("\nHead Map (keys < 103): " + employeeMap.headMap(103));
        System.out.println("Tail Map (keys >= 103): " + employeeMap.tailMap(103));
        System.out.println("Sub Map (keys from 101 to 104): " + employeeMap.subMap(101, 104));
    }
}
