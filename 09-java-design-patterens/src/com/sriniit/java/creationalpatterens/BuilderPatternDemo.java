package com.sriniit.java.creationalpatterens;
 class User {
    private final String firstName; // required
    private final String lastName;  // required
    private final int age;          // optional
    private final String phone;     // optional
    private final String address;   // optional

    // private constructor (only Builder can create)
    private User(Builder builder) {
        this.firstName = builder.firstName;
        this.lastName = builder.lastName;
        this.age = builder.age;
        this.phone = builder.phone;
        this.address = builder.address;
    }

    // static nested Builder class
    public static class Builder {
        private final String firstName;
        private final String lastName;
        private int age;
        private String phone;
        private String address;

        // constructor with required fields
        public Builder(String firstName, String lastName) {
            this.firstName = firstName;
            this.lastName = lastName;
        }

        // optional setters return Builder (fluent API)
        public Builder age(int age) {
            this.age = age;
            return this;
        }
        public Builder phone(String phone) {
            this.phone = phone;
            return this;
        }
        public Builder address(String address) {
            this.address = address;
            return this;
        }

        // final build method
        public User build() {
            return new User(this);
        }
    }

    @Override
    public String toString() {
        return "User: " + firstName + " " + lastName + 
               " [age=" + age + ", phone=" + phone + ", address=" + address + "]";
    }
}


public class BuilderPatternDemo {
    public static void main(String[] args) {
    	User user1 = new User.Builder("Srinivas", "B")
                            .age(30)
                            .phone("9701491969")
                            .address("Hyderabad")
                            .build();

    	User user2 = new User.Builder("Ravi", "K").build();

        System.out.println(user1);
        System.out.println(user2);
    }
}

