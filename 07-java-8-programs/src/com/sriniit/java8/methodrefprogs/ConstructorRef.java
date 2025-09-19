package com.sriniit.java8.methodrefprogs;
import java.util.function.Supplier;
import java.util.ArrayList;

public class ConstructorRef {
    public static void main(String[] args) {
        Supplier<ArrayList<String>> listSupplier = ArrayList::new;

        ArrayList<String> list = listSupplier.get();
        list.add("Hello");
        System.out.println(list); // Output: [Hello]
    }
}
