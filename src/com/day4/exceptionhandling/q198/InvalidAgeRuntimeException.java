package com.day4.exceptionhandling.q198;



//Custom unchecked exception class (extends RuntimeException)
class InvalidAgeRuntimeException extends RuntimeException {
 // Constructor to pass a custom error message
 public InvalidAgeRuntimeException(String message) {
     super(message);
 }
}