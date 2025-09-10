package com.day4.declarationaccessmodifiers;


class MySingleton {
    private static MySingleton instance;

    // 👇 Private constructor (prevents direct new)
    private MySingleton() {
        System.out.println("Private constructor called");
    }

    // 👇 Public static factory method
    public static MySingleton getInstance() {
        if (instance == null) {
            instance = new MySingleton();
        }
        return instance;
    }
}

public class Q180FactoryDemo {
    public static void main(String[] args) {
        // MySingleton obj = new MySingleton();  // ❌ Compilation error: constructor is private

        MySingleton obj1 = MySingleton.getInstance(); // ✅ Created via factory method
        MySingleton obj2 = MySingleton.getInstance(); // ✅ Same instance returned

        System.out.println("obj1 == obj2 ? " + (obj1 == obj2));
    }
}

/*
Key Points:
1. Constructor is private, so external "new" is not allowed.
   -> new MySingleton();  // ERROR

2. Instance is created using public static factory method getInstance().

3. obj1 and obj2 point to the same object (singleton style).

Output:
Private constructor called
obj1 == obj2 ? true
*/
