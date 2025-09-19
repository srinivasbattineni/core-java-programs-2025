//Increment / Decrement Operators
//Write a program to demonstrate the difference between pre-increment (++a) and post-increment (a++) 
//with print statements.

package com.sriniit.operatorsprogs;
public class IncrementDemo {
    public static void main(String[] args) {
        int a = 5;

        System.out.println("Original value of a: " + a);

        int pre = ++a; // Pre-increment: increase first, then use
        System.out.println("After pre-increment (++a): " + pre);

        int post = a++; // Post-increment: use first, then increase
        System.out.println("After post-increment (a++): " + post);

        System.out.println("Final value of a: " + a);
    }
}