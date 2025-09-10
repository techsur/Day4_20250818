package com.day4.declarationaccessmodifiers;


//✅ Enum Singleton
enum MyEnumSingleton {
 INSTANCE;  // the only instance

 public void showMessage() {
     System.out.println("Hello from Enum Singleton!");
 }
}

public class Q181EnumSingletonDemo {
 public static void main(String[] args) {
     // Accessing the single instance
     MyEnumSingleton singleton = MyEnumSingleton.INSTANCE;

     singleton.showMessage();

     // Comparing references
     MyEnumSingleton s1 = MyEnumSingleton.INSTANCE;
     MyEnumSingleton s2 = MyEnumSingleton.INSTANCE;

     System.out.println("s1 == s2 ? " + (s1 == s2));
 }
}

/*
Key Points:
1. Enum in Java ensures:
- Single instance (thread-safe, handled by JVM).
- Automatically handles serialization.
- Protects against reflection attacks.

2. INSTANCE is the only object created.

Output:
Hello from Enum Singleton!
s1 == s2 ? true
*/
