package com.sriniit.sortingprogs;

import java.util.ArrayList;
import java.util.Collections;

 class Student implements Comparable<Student> {
    int id;
    String name;
    int age;

    public Student(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    // compareTo method based on age
    @Override
    public int compareTo(Student other) {
       // return this.age - other.age; // ascending order
      //  return other.age - this.age;   //descending order
    //	return this.id-other.id;
    	return other.id-this.id;
    }

    @Override
    public String toString() {
        return id + " - " + name + " - " + age;
    }
}


public class ComparableDemo {
    public static void main(String[] args) {
        ArrayList<Student> studentList = new ArrayList<>();

        studentList.add(new Student(101, "Ravi", 25));
        studentList.add(new Student(102, "Anita", 22));
        studentList.add(new Student(103, "John", 28));

        System.out.println("Before Sorting:");
        for (Student s : studentList) {
            System.out.println(s);
        }

        // Sorting students based on age using Comparable
        Collections.sort(studentList);

        System.out.println("\nAfter Sorting by Age:");
        for (Student s : studentList) {
            System.out.println(s);
        }
    }
}
