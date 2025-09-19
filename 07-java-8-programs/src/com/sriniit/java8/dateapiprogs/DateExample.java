package com.sriniit.java8.dateapiprogs;
import java.time.LocalDate;

public class DateExample {
    public static void main(String[] args) {
        LocalDate today = LocalDate.now();
        LocalDate birthday = LocalDate.of(1995, 12, 25);

        System.out.println("Today: " + today);
        System.out.println("Birthday: " + birthday);
    }
}
