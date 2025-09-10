package com.day4.declarationaccessmodifiers;


/*
Q183. Define two interfaces with the same default method signature;
implement both in one class and resolve the diamond by overriding the method.
*/

// ✅ First interface with default method
interface InterfaceA {
    default void greet() {
        System.out.println("Hello from InterfaceA");
    }
}

// ✅ Second interface with same default method
interface InterfaceB {
    default void greet() {
        System.out.println("Hello from InterfaceB");
    }
}

// ✅ Class implements both interfaces
class MyClass implements InterfaceA, InterfaceB {
    // ❌ Compilation error if we don't override greet()
    // Reason: Diamond problem (ambiguous which default to inherit).
    
    @Override
    public void greet() {
        // We must explicitly resolve ambiguity:
        InterfaceA.super.greet(); // Call InterfaceA's version
        InterfaceB.super.greet(); // Call InterfaceB's version
        System.out.println("Resolved in MyClass");
    }
}

public class Q183DiamondDemo {
    public static void main(String[] args) {
        MyClass obj = new MyClass();
        obj.greet();
    }
}

/*
Key Points:
1. If two interfaces define the same default method signature,
   the implementing class MUST override it, otherwise compilation fails.
   (error: class MyClass inherits unrelated defaults for greet() from InterfaceA and InterfaceB)

2. Resolution can be done by:
   - Overriding greet() in MyClass
   - Optionally calling InterfaceA.super.greet() or InterfaceB.super.greet() inside.

Output:
Hello from InterfaceA
Hello from InterfaceB
Resolved in MyClass
*/
