package com.day4.declarationaccessmodifiers.q188.pvt;


/*
Q188. Create a package-private class with package-private constructor; 
try to instantiate it from outside the package and fix it by providing a public 
factory method in a public class.
*/

//✅ Package-private class (no public keyword)
class SecretClass {
 // ✅ Package-private constructor
 SecretClass() {
     System.out.println("SecretClass constructor called");
 }

 public void reveal() {
     System.out.println("SecretClass reveal method");
 }
}

