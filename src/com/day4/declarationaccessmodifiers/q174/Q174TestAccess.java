package com.day4.declarationaccessmodifiers.q174;

public class Q174TestAccess {

	    public static void main(String[] args) {
	        ClassA a = new ClassA();
	        ClassB b = new ClassB();

	        // Accessing public field
	        System.out.println("ClassA publicField = " + a.publicField);

	        // Accessing package-private field (allowed since same package)
	        System.out.println("ClassB defaultField = " + b.defaultField);
	    }
	}


//A public field is accessible everywhere (same package + other packages).

//A package-private (no modifier) field is only accessible within the same package.

//That’s why TestAccess (in the same package) can read both.