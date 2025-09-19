package com.sriniit.java8.dateapiprogs;
import java.time.LocalTime;

public class TimeExample {
    public static void main(String[] args) {
        LocalTime now = LocalTime.now();
        LocalTime time = LocalTime.of(9, 30);

        System.out.println("Current Time: " + now);
        System.out.println("Meeting Time: " + time);
    }
}
