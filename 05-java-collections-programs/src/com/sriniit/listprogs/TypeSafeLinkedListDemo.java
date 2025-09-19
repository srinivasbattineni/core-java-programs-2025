package com.sriniit.listprogs;
import java.util.LinkedList;

class Student1 {
    private int id;
    private String name;
    private double grade;

    public Student1(int id, String name, double grade) {
        this.id = id;
        this.name = name;
        this.grade = grade;
    }

    public void displayInfo() {
        System.out.println("ID: " + id + ", Name: " + name + ", Grade: " + grade);
    }
}

public class TypeSafeLinkedListDemo {
    public static void main(String[] args) {
        // Creating a LinkedList of Student objects
        LinkedList<Student1> studentList = new LinkedList<>();

        // Adding Student objects to the list
        studentList.add(new Student1(101, "Alice", 88.5));
        studentList.add(new Student1(102, "Bob", 91.0));
        studentList.add(new Student1(103, "Charlie", 79.2));

        // Displaying all students
        System.out.println("Student Details:");
        for (Student1 s : studentList) {
            s.displayInfo();
        }
    }
}
