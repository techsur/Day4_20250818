package com.day4.declarationaccessmodifiers.q176.pkg2;

//================= pkg2/NonSubTest.java =================


import com.day4.declarationaccessmodifiers.q176.pkg1.AccessDemo;

public class NonSubTest {
 public static void main(String[] args) {
     AccessDemo obj = new AccessDemo();

     // ✅ Accessible:
     // obj.privateField; ❌ not visible
     // obj.packageField; ❌ not visible
     // obj.protectedField; ❌ not visible (not a subclass, diff package)
     System.out.println(obj.publicField); // 4

     // ✅ Getters:
     // obj.getPrivateField(); ❌ not visible
     // obj.getPackageField(); ❌ not visible
     // obj.getProtectedField(); ❌ not visible
     System.out.println(obj.getPublicField()); // 4
 }
}

/*
Output:
4
4
*/


/*
================ Summary ================
- private → only same class.
- package-private → same package only.
- protected → same package + subclasses (diff pkg).
- public → everywhere.
- Getter/setter access follows same rules.
*/