package com.day4.declarationaccessmodifiers;


/*
Q185. Write a @FunctionalInterface and use a lambda to implement it in main.
*/

@FunctionalInterface
interface MyFunction {
    void execute(String message); // Single abstract method
}

public class Q185FunctionalInterfaceDemo {
    public static void main(String[] args) {
        // ✅ Using lambda expression to implement the functional interface
        MyFunction func = msg -> System.out.println("Lambda says: " + msg);

        func.execute("Hello, Functional Interface!");

        // Can create another lambda
        MyFunction greet = msg -> System.out.println("Greetings: " + msg);
        greet.execute("Good Morning!");
    }
}

/*
Key Points:
1. @FunctionalInterface ensures only ONE abstract method exists.
2. Lambda expressions provide concise implementation of functional interfaces.
3. Can create multiple lambda instances with different behavior.

Output:
Lambda says: Hello, Functional Interface!
Greetings: Good Morning!
*/
