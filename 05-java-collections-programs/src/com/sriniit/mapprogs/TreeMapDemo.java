package com.sriniit.mapprogs;
import java.util.TreeMap;
import java.util.Map;

public class TreeMapDemo {

    public static void main(String[] args) {

        // Creating a TreeMap
        TreeMap<Integer, String> studentMap = new TreeMap<>();

        // Adding key-value pairs
        studentMap.put(104, "Sneha");
        studentMap.put(101, "Amit");
        studentMap.put(103, "Rahul");
        studentMap.put(102, "Priya");

        // Printing the TreeMap - keys will be in sorted order
        System.out.println("Student TreeMap (Sorted by Student ID):");
        for (Map.Entry<Integer, String> entry : studentMap.entrySet()) {
            System.out.println("Student ID: " + entry.getKey() + ", Name: " + entry.getValue());
        }

        // Some TreeMap-specific operations
        System.out.println("\nFirst Entry: " + studentMap.firstEntry());
        System.out.println("Last Entry: " + studentMap.lastEntry());
        System.out.println("Head Map (IDs < 103): " + studentMap.headMap(103));
        System.out.println("Tail Map (IDs >= 103): " + studentMap.tailMap(103));
        System.out.println("Sub Map (IDs from 101 to 104): " + studentMap.subMap(101, 104)); // excludes 104
    }
}
