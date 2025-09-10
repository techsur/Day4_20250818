package com.day4.declarationaccessmodifiers.q195.pkg2;


public interface MyInterface {

 // Private method that will be used by default methods
 private String getPrefix() {
     return "Hello from private method!";
 }

 // Default method 1
 default void greetUser(String name) {
     // Calling the private method inside the default method
     System.out.println(getPrefix() + " " + name);
 }

 // Default method 2
 default void greetAdmin(String name) {
     // Calling the private method inside the default method
     System.out.println(getPrefix() + " Admin " + name);
 }
}
