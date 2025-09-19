package com.sriniit.java8.progs;
import java.util.Base64;

public class Base64Example {
    public static void main(String[] args) {

        String password = "Hi@65-htg";

        // Encode
        String encodedString = Base64.getEncoder().encodeToString(password.getBytes());
        System.out.println("Encoded: " + encodedString);

        // Decode
        byte[] decodedBytes = Base64.getDecoder().decode(encodedString);
        String decodedString = new String(decodedBytes);
        System.out.println("Decoded: " + decodedString);
    }
}
