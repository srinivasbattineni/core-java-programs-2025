package com.sriniit.java.creationalpatterens;
 class Singleton {

    // 1. Private static instance of the class (the single object)
    private static Singleton instance;

    // 2. Private constructor to prevent instantiation from other classes
    private Singleton() {
        // Initialization code can be written here
        System.out.println("Singleton instance created!");
    }

    // 3. Public static method to provide global access point to the instance
    public static Singleton getInstance() {
        if (instance == null) {
            instance = new Singleton();
        }
        return instance;
    }

}

public  class SingletonPatternDemo {
    public static void main(String[] args) {

          // Get the only instance of SingletonPatternDemo
        Singleton object1 = Singleton.getInstance();
        Singleton object2 = Singleton.getInstance();

       
        // Verify that both references point to the SAME object
        System.out.println("Are both references the same instance? " + (object1 == object2));

        // Print the hashcodes to prove it
        System.out.println("HashCode of object1: " + System.identityHashCode(object1));
        System.out.println("HashCode of object2: " + System.identityHashCode(object2));
    }
}