package com.sriniit.mapprogs;
import java.util.Hashtable;
import java.util.Enumeration;

public class HashTableDemo {

    public static void main(String[] args) {
        
        // Creating a Hashtable with Integer keys and String values
        Hashtable<Integer, String> employeeTable = new Hashtable<>();

        // Adding key-value pairs
        employeeTable.put(101, "Alice");
        employeeTable.put(102, "Bob");
        employeeTable.put(103, "Charlie");
        employeeTable.put(104, "Diana");

        // Printing the Hashtable
        System.out.println("Employee Hashtable:");
        for (Integer key : employeeTable.keySet()) {
            System.out.println("ID: " + key + ", Name: " + employeeTable.get(key));
        }

        // Using Enumeration to iterate
        System.out.println("\nUsing Enumeration:");
        Enumeration<Integer> keys = employeeTable.keys();
        while (keys.hasMoreElements()) {
            Integer key = keys.nextElement();
            System.out.println("ID: " + key + ", Name: " + employeeTable.get(key));
        }
    }
}
