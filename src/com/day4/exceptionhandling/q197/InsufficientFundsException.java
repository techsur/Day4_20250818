package com.day4.exceptionhandling.q197;

//Custom checked exception class
class InsufficientFundsException extends Exception {
 // Constructor to pass a custom error message
 public InsufficientFundsException(String message) {
     super(message);
 }
}