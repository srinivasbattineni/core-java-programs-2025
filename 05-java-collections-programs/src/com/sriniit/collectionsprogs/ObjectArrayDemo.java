package com.sriniit.collectionsprogs;
 class Student {
    String name;
    int age;

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void display() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
 }
    
    public class ObjectArrayDemo{

    public static void main(String[] args) {
        // Creating an object array to hold Student objects
    	Student[] students = new Student[3];

        students[0] = new Student("Srini", 21);
        students[1] = new Student("Yeswanth", 22);
        students[2] = new Student("Yojith", 20);

        for (Student s : students) {
            s.display();
        }
    }
}
