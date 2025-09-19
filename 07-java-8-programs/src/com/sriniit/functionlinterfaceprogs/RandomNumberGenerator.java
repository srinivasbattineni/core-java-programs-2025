package com.sriniit.functionlinterfaceprogs;
import java.util.Random;

public class RandomNumberGenerator {

    // Traditional method that returns a random number
    public static int getRandomNumber() {
        return new Random().nextInt(100);
    }

    public static void main(String[] args) {
        System.out.println("Random Number: " + getRandomNumber());
        System.out.println("Another Random Number: " + getRandomNumber());
    }
}
