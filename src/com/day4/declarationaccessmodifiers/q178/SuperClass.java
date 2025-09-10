package com.day4.declarationaccessmodifiers.q178;

class SuperClass {
    public final void display() {
        System.out.println("Final method in SuperClass");
    }
}

/*
- The method 'display()' is declared 'final'.
- This means subclasses can use it, but CANNOT override it.
*/