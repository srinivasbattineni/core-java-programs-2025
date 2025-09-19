package com.sriniit.langpackage;
// Mutable class
class MutableStudent {
    private String name;

    public MutableStudent(String name) {
        this.name = name;
    }

    // Getter
    public String getName() {
        return name;
    }

    // Setter (allows modification)
    public void setName(String name) {
        this.name = name;
    }
}

public class MutableDemo {
    public static void main(String[] args) {
        MutableStudent student = new MutableStudent("Alice");
        System.out.println("Before change: " + student.getName());

        // Modify state
        student.setName("Bob");
        System.out.println("After change: " + student.getName());
    }
}
