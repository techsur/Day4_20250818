package com.day4.declarationaccessmodifiers;


/*
Q184. Create an interface that extends another interface and add an additional method;
implement the child interface.
*/

// ✅ Parent interface
interface ParentInterface {
    void parentMethod();
}

// ✅ Child interface extends parent
interface ChildInterface extends ParentInterface {
    void childMethod();
}

// ✅ Implement child interface (must implement both methods)
class MyImplementation1 implements ChildInterface {
    @Override
    public void parentMethod() {
        System.out.println("Parent method implementation");
    }

    @Override
    public void childMethod() {
        System.out.println("Child method implementation");
    }
}

public class Q184InterfaceExtendDemo {
    public static void main(String[] args) {
        MyImplementation1 obj = new MyImplementation1();
        obj.parentMethod();
        obj.childMethod();

        // Interface reference
        ParentInterface ref = obj;
        ref.parentMethod();
        // ref.childMethod(); // ❌ Compile error (not in ParentInterface)
    }
}

/*
Key Points:
1. An interface can extend another interface (like class inheritance, but only interfaces).
2. A class implementing the child interface must implement ALL methods
   from both parent and child interfaces.
3. ParentInterface reference can only access parent methods.

Output:
Parent method implementation
Child method implementation
Parent method implementation
*/
