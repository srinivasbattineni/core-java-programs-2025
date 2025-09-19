//Java Program: Print Default Values of Primitive Data Types

package com.sriniit.variabledatatypeprogs;
public class DefaultValuesDemo {

    // Declare primitive data types without initializing (instance variables)
    byte defaultByte;
    short defaultShort;
    int defaultInt;
    long defaultLong;
    float defaultFloat;
    double defaultDouble;
    char defaultChar;
    boolean defaultBoolean;

    public static void main(String[] args) {
        // Create an object to access instance variables
        DefaultValuesDemo demo = new DefaultValuesDemo();

        // Print default values
        System.out.println("Default byte    : " + demo.defaultByte);
        System.out.println("Default short   : " + demo.defaultShort);
        System.out.println("Default int     : " + demo.defaultInt);
        System.out.println("Default long    : " + demo.defaultLong);
        System.out.println("Default float   : " + demo.defaultFloat);
        System.out.println("Default double  : " + demo.defaultDouble);
        System.out.println("Default char    : [" + demo.defaultChar + "]");
        System.out.println("Default boolean : " + demo.defaultBoolean);
    }
}
