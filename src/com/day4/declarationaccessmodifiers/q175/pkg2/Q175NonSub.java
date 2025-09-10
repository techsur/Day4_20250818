package com.day4.declarationaccessmodifiers.q175.pkg2;

//================= pkg2/NonSub.java =================


import com.day4.declarationaccessmodifiers.q175.pkg1.Base;

public class Q175NonSub {
 public static void main(String[] args) {
     Base b = new Base();
     System.out.println("Q175NonSub");

     // ❌ Not allowed: NonSub is not a subclass, and in different package
     // b.showMessage(); // Compile-time error
 }
}

/*
Key points:
- NonSub is NOT a subclass, so it cannot access `protected` members from another package.
- Uncomment line → compile error: "showMessage() has protected access in Base".
*/