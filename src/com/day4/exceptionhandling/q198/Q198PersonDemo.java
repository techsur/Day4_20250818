package com.day4.exceptionhandling.q198;



public class Q198PersonDemo {

    public static void main(String[] args) {
        // Create a person object
        Person person = new Person();

        // Attempt to set a negative age
        try {
            // This will throw InvalidAgeRuntimeException as age is less than 0
            person.setAge(-5);
        } catch (InvalidAgeRuntimeException e) {
            // Catch the custom unchecked exception and print the message
            System.out.println("Error: " + e.getMessage());
        }

        // Attempt to set a valid age
        try {
            // This will be successful as age is positive
            person.setAge(25);
            System.out.println("Age set successfully! Age: " + person.getAge());
        } catch (InvalidAgeRuntimeException e) {
            // This will not be triggered
            System.out.println("Error: " + e.getMessage());
        }
    }
}

// Expected output:
// Error: Age cannot be negative: -5
// Age set successfully! Age: 25