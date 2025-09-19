package com.sriniit.java.creationalpatterens;

//Product interface
 interface Vehicle {
 void drive();
 String getType();
}

//Concrete products
 class Car implements Vehicle {
 @Override
 public void drive() {
     System.out.println("Driving a car...");
 }
 
 @Override
 public String getType() {
     return "Car";
 }
}

 class Motorcycle implements Vehicle {
 @Override
 public void drive() {
     System.out.println("Riding a motorcycle...");
 }
 
 @Override
 public String getType() {
     return "Motorcycle";
 }
}

 class Truck implements Vehicle {
 @Override
 public void drive() {
     System.out.println("Driving a truck...");
 }
 
 @Override
 public String getType() {
     return "Truck";
 }
}




//Factory class
 class VehicleFactory {
 
 // Factory method
 public static Vehicle createVehicle(String type) {
     switch (type.toLowerCase()) {
         case "car":
             return new Car();
         case "motorcycle":
             return new Motorcycle();
         case "truck":
             return new Truck();
         default:
             throw new IllegalArgumentException("Unknown vehicle type: " + type);
     }
 }
 
 // Alternative factory method using enum
 public static Vehicle createVehicle(VehicleType type) {
     return type.getVehicle();
 }
}
 
  enum VehicleType {
	    CAR {
	        @Override
	        public Vehicle getVehicle() {
	            return new Car();
	        }
	    },
	    MOTORCYCLE {
	        @Override
	        public Vehicle getVehicle() {
	            return new Motorcycle();
	        }
	    },
	    TRUCK {
	        @Override
	        public Vehicle getVehicle() {
	            return new Truck();
	        }
	    };
	    
	    public abstract Vehicle getVehicle();
	}
//Client code
public class FactoryPatternVehicleDemo {
 public static void main(String[] args) {
     // Using string-based factory method
     Vehicle car = VehicleFactory.createVehicle("car");
     Vehicle motorcycle = VehicleFactory.createVehicle("motorcycle");
     Vehicle truck = VehicleFactory.createVehicle("truck");
     
     car.drive();        // Output: Driving a car...
     motorcycle.drive(); // Output: Riding a motorcycle...
     truck.drive();      // Output: Driving a truck...
     
     // Using enum-based factory method (more type-safe)
     Vehicle car2 = VehicleFactory.createVehicle(VehicleType.CAR);
     System.out.println("Vehicle type: " + car2.getType()); // Output: Vehicle type: Car
     
     // Example with user input
     String userChoice = "car"; // This could come from user input
     Vehicle userVehicle = VehicleFactory.createVehicle(userChoice);
     userVehicle.drive();
 }
}
