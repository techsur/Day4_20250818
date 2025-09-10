package com.day4.declarationaccessmodifiers;


/*
Q186. Create an interface with nested interface and nested class; 
instantiate the nested class and use nested interface in a method parameter.
*/

interface OuterInterface {

    // ✅ Nested interface
    interface NestedInterface {
        void nestedMethod();
    }

    // ✅ Nested class
    class NestedClass {
        public void show() {
            System.out.println("Inside NestedClass");
        }
    }

    // Method using nested interface as parameter
    void perform(NestedInterface ni);
}

// ✅ Implementation of OuterInterface
class OuterImpl implements OuterInterface {
    @Override
    public void perform(NestedInterface ni) {
        System.out.println("Performing with NestedInterface:");
        ni.nestedMethod();
    }
}

public class Q186NestedDemo {
    public static void main(String[] args) {
        // Instantiate nested class
        OuterInterface.NestedClass nc = new OuterInterface.NestedClass();
        nc.show(); // Output: Inside NestedClass

        // Instantiate OuterInterface implementation
        OuterInterface impl = new OuterImpl();

        // Pass lambda implementing nested interface
        impl.perform(() -> System.out.println("NestedInterface method called"));
    }
}

/*
Key Points:
1. Interfaces can contain nested interfaces and nested classes.
2. Nested classes inside interface are implicitly public and static.
3. Nested interfaces are implicitly public and static.
4. Nested interface can be used as a type in method parameters.

Output:
Inside NestedClass
Performing with NestedInterface:
NestedInterface method called
*/
