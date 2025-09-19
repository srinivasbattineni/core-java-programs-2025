//Traffic light simulator.
//Take a color as input (Red, Yellow, Green) and use a switch statement to print the corresponding action (Stop, Ready, Go).
package com.sriniit.conditionalstatementprogs;
import java.util.Scanner;

public class TrafficLightSimulator {

    public static void main(String[] args) {

        // Step 1: Create Scanner object to take input
        Scanner scanner = new Scanner(System.in);

        // Step 2: Ask user to enter a traffic light color
        System.out.print("Enter traffic light color (Red, Yellow, Green): ");
        String color = scanner.nextLine().toLowerCase(); // Convert to lowercase to handle any case input

        // Step 3: Use switch to determine action
        switch (color) {
            case "red":
                System.out.println("Stop 🚦");
                break;
            case "yellow":
                System.out.println("Ready ⚠️");
                break;
            case "green":
                System.out.println("Go ✅");
                break;
            default:
                System.out.println("Invalid color! Please enter Red, Yellow, or Green.");
        }

        // Step 4: Close the scanner
        scanner.close();
    }
}