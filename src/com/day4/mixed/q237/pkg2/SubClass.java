package com.day4.mixed.q237.pkg2;

import com.day4.mixed.q237.pkg1.BaseClass;

//File: B/SubClass.java
//package B;

//import A.BaseClass;

public class SubClass extends BaseClass {

 // Constructor in subclass
 public SubClass(String name) {
     super(name);  // Calls the protected constructor of the base class
     System.out.println("SubClass constructor: " + name);
 }

 // Additional method specific to SubClass
 public void showDetails() {
     System.out.println("SubClass showDetails: " + name);
 }
}
