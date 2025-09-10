package com.day4.declarationaccessmodifiers.q175.pkg1;

//================= pkg1/Base.java =================


public class Base {
 protected void showMessage() {
     System.out.println("Hello from Base (protected method)");
 }
}

/*
Key point:
- `showMessage()` is declared `protected`.
- Accessible in the same package + in subclasses (even if subclass is in a different package).
*/