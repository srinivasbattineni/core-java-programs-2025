package com.sriniit.java8.methodrefprogs;
import java.util.function.Function;

public class StaticMethodRef {
    public static int square(int x) {
        return x * x;
    }

    public static void main(String[] args) {
       Function<Integer, Integer> f = StaticMethodRef::square;
        System.out.println(f.apply(5)); // Output: 25
    	
    	System.out.println(square(10));
    }
}
