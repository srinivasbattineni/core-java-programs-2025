package com.sriniit.java.creationalpatterens;

 class SingletonThreadSafe {

    // Use the 'volatile' keyword to ensure thread visibility
    private static volatile SingletonThreadSafe instance;

    private SingletonThreadSafe() {
        System.out.println("Singleton instance created!");
    }

    public static SingletonThreadSafe getInstance() {
        if (instance == null) { // First check (without locking for performance)
            synchronized (SingletonThreadSafe.class) { // Lock on the class
                if (instance == null) { // Second check (inside the lock)
                    instance = new SingletonThreadSafe();
                }
            }
        }
        return instance;
    }

 }

public  class SingletonPatternDemoThreadSafe {
    public static void main(String[] args) {

        
        // Get the only instance of SingletonPatternDemo
    	SingletonThreadSafe object1 = SingletonThreadSafe.getInstance();
    	SingletonThreadSafe object2 = SingletonThreadSafe.getInstance();

       
        // Verify that both references point to the SAME object
        System.out.println("Are both references the same instance? " + (object1 == object2));

        // Print the hashcodes to prove it
        System.out.println("HashCode of object1: " + System.identityHashCode(object1));
        System.out.println("HashCode of object2: " + System.identityHashCode(object2));
    }
}