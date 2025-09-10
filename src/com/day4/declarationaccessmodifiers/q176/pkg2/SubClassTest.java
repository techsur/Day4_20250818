package com.day4.declarationaccessmodifiers.q176.pkg2;

//================= pkg2/SubClassTest.java =================


import com.day4.declarationaccessmodifiers.q176.pkg1.AccessDemo;

public class SubClassTest extends AccessDemo {
 public static void main(String[] args) {
     SubClassTest obj = new SubClassTest();

     // ✅ Accessible:
     // obj.privateField; ❌ not visible
     // obj.packageField; ❌ not visible (different package)
     System.out.println(obj.protectedField);  // 3
     System.out.println(obj.publicField);     // 4

     // ✅ Getter methods:
     // obj.getPrivateField(); ❌ not visible
     // obj.getPackageField(); ❌ not visible
     System.out.println(obj.getProtectedField()); // 3
     System.out.println(obj.getPublicField());    // 4
 }
}

/*
Output:
3
4
3
4
*/