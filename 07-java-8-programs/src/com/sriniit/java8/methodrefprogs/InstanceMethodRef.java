package com.sriniit.java8.methodrefprogs;
import java.util.Arrays;
import java.util.List;

public class InstanceMethodRef {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Ram", "Shyam", "Mohan");

        // Method reference
        names.forEach(System.out::println);
    }
}
