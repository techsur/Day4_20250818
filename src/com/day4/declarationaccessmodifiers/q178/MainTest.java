package com.day4.declarationaccessmodifiers.q178;

public class MainTest {
    public static void main(String[] args) {
        SuperClass s = new SuperClass();
        s.display();   // Output: Final method in SuperClass

        SubClass sub = new SubClass();
        sub.display(); // Inherited final method works
        sub.extraMethod(); // Output: Extra method in SubClass
    }
}

/*
Actual Output (without override attempt):
Final method in SuperClass
Final method in SuperClass
Extra method in SubClass
*/
