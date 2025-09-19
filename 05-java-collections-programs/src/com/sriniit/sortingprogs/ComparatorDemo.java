package com.sriniit.sortingprogs;
import java.util.*;


class Student1 {
    int id;
    String name;
    int age;

    public Student1(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return id + " - " + name + " - " + age;
    }
}

public class ComparatorDemo {
    public static void main(String[] args) {
        List<Student1> studentList = new ArrayList<>();

        studentList.add(new Student1(101, "Ravi", 25));
        studentList.add(new Student1(102, "Anita", 22));
        studentList.add(new Student1(103, "John", 28));
        studentList.add(new Student1(104, "Bob", 22));

        System.out.println("Original List:");
        studentList.forEach(System.out::println);

        // Sort by name (alphabetically)
        Collections.sort(studentList, new Comparator<Student1>() {
            public int compare(Student1 s1, Student1 s2) {
                return s1.name.compareTo(s2.name);
            }
        });

        System.out.println("\nSorted by Name:");
//       studentList.forEach(System.out::println);
        for (Student1 s : studentList) {
            System.out.println(s);
        }

        // Sort by age (descending order)
        Collections.sort(studentList, new Comparator<Student1>() {
            public int compare(Student1 s1, Student1 s2) {
                return Integer.compare(s2.age, s1.age); // descending
            }
        });

        System.out.println("\nSorted by Age (Descending):");
        studentList.forEach(System.out::println);
    }
}
