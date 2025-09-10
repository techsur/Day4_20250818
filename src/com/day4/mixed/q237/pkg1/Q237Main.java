package com.day4.mixed.q237.pkg1;

import com.day4.mixed.q237.pkg2.SubClass;

//File: A/Main.java
//package A;

//import B.SubClass;

public class Q237Main {
 public static void main(String[] args) {
     // Direct instantiation of the base class (not allowed due to protected constructor)
     // BaseClass base = new BaseClass("Base"); // This will result in a compile-time error

     // Correct instantiation using the companion factory
     BaseClass base = BaseClass.createInstance("Base Object");
     base.display();

     // Instantiating subclass
     SubClass subClass = new SubClass("SubClass Object");
     subClass.showDetails();
 }
}
