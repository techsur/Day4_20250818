package com.day4.declarationaccessmodifiers.q179;



public class Outer {

    // ===== Static Nested Class =====
    static class StaticNested {
        public void show() {
            System.out.println("Inside Static Nested Class");
        }
    }

    // ===== Non-static Inner Class =====
    class Inner {
        public void show() {
            System.out.println("Inside Non-static Inner Class");
        }
    }

    public static void main(String[] args) {
        // === Create instance of Static Nested Class ===
        Outer.StaticNested sn = new Outer.StaticNested();
        sn.show(); // Output: Inside Static Nested Class

        // === Create instance of Inner Class ===
        // Need an Outer object first
        Outer outer = new Outer();
        Outer.Inner in = outer.new Inner();
        in.show(); // Output: Inside Non-static Inner Class
    }
}

/*
Key Points:
1. Static nested class can be instantiated directly using:
       Outer.StaticNested obj = new Outer.StaticNested();
   No need for Outer object.

2. Non-static inner class requires an instance of Outer:
       Outer outer = new Outer();
       Outer.Inner obj = outer.new Inner();

Output:
Inside Static Nested Class
Inside Non-static Inner Class
*/
