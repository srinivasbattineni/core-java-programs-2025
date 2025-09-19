package com.sriniit.langpackage;
// Immutable class
final class ImmutableStudent {
    private final String name;

    public ImmutableStudent(String name) {
        this.name = name;
    }

    // Only getter, no setter
    public String getName() {
        return name;
    }
    
   
}

public class ImmutableDemo {
    public static void main(String[] args) {
        ImmutableStudent student = new ImmutableStudent("Alice");
        System.out.println("Before change: " + student.getName());

        // Cannot modify, no setter available
        // student.setName("Bob");  // ? Not allowed

        // Create new object instead
        ImmutableStudent newStudent = new ImmutableStudent("Bob");
        System.out.println("After change: " + newStudent.getName());
    }
}
