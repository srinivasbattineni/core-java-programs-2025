package com.sriniit.java8.optionalprogs;
import java.util.Optional;

public class WithOptionalExample {
    public static void main(String[] args) {
        Optional<String> name = getName();

        // Option 1: Check and use
        if (name.isPresent()) {
            System.out.println("Length: " + name.get().length());
        } else {
            System.out.println("Name is not present");
        }

        // Option 2: Provide default value
        System.out.println("Name: " + name.orElse("Default User"));
    }

    public static Optional<String> getName() {
        // Simulate present value
        // return Optional.of("Srinivas");

        // Simulate empty
        return Optional.empty();
    }
}
