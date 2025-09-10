package com.day4.declarationaccessmodifiers.q176.pkg1;

//================= pkg1/SamePackageTest.java =================


public class SamePackageTest {
 public static void main(String[] args) {
     AccessDemo obj = new AccessDemo();

     // ✅ Can access directly:
     // obj.privateField; ❌ compile error (private)
     System.out.println(obj.packageField);    // 2
     System.out.println(obj.protectedField);  // 3
     System.out.println(obj.publicField);     // 4

     // ✅ Can use getters (depending on visibility)
     // obj.getPrivateField(); ❌ compile error (private)
     System.out.println(obj.getPackageField());   // 2
     System.out.println(obj.getProtectedField()); // 3
     System.out.println(obj.getPublicField());    // 4
 }
}

/*
Output:
2
3
4
2
3
4
*/