package com.sriniit.java8.optionalprogs;
public class WithoutOptionalExample {
    public static void main(String[] args) {
        String name = getName();

        if (name != null) {
            System.out.println("Length: " + name.length());
        } else {
            System.out.println("Name is null!");
        }
    }

    // This method may return null
    public static String getName() {
        // Simulate value
        // return "Srinivas";
        
        // Simulate null
        return null;
    }
}
