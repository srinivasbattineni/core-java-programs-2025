package com.sriniit.mapprogs;
import java.util.Properties;
import java.io.FileOutputStream;
import java.io.FileInputStream;
import java.io.IOException;

public class PropertiesDemo {

    public static void main(String[] args) throws IOException {
        // Creating a Properties object
        Properties props = new Properties();

        // Setting properties
        props.setProperty("url", "jdbc:mysql://localhost:3306/mydb");
        props.setProperty("username", "admin");
        props.setProperty("password", "admin123");

        // Storing the properties to a file
        FileOutputStream fos = new FileOutputStream("config.properties");
        props.store(fos, "Database Configuration");
        fos.close();

        // Reading the properties from the file
        Properties readProps = new Properties();
        FileInputStream fis = new FileInputStream("config.properties");
        readProps.load(fis);
        fis.close();

        // Printing loaded properties
        System.out.println("Database Configuration:");
        System.out.println("URL      : " + readProps.getProperty("url"));
        System.out.println("Username : " + readProps.getProperty("username"));
        System.out.println("Password : " + readProps.getProperty("password"));
    }
}
