//Java Program: Swap Two Numbers Using a Third Variable
package com.sriniit.variabledatatypeprogs;
public class SwapWithThirdVariable {

    public static void main(String[] args) {
        
        // Declare and initialize two variables
        int a = 10;
        int b = 20;

        System.out.println("Before Swapping:");
        System.out.println("a = " + a);
        System.out.println("b = " + b);

        // Swapping using a third variable
        int temp = a;
        a = b;
        b = temp;

        System.out.println("\nAfter Swapping:");
        System.out.println("a = " + a);
        System.out.println("b = " + b);
    }
}
