package com.day4.declarationaccessmodifiers.q176.pkg1;


//================= pkg1/AccessDemo.java =================


public class AccessDemo {
 private int privateField = 1;
 int packageField = 2;               // package-private (default)
 protected int protectedField = 3;
 public int publicField = 4;

 // --- Getters/Setters ---
 private int getPrivateField() { return privateField; }
 private void setPrivateField(int v) { privateField = v; }

 int getPackageField() { return packageField; }
 void setPackageField(int v) { packageField = v; }

 protected int getProtectedField() { return protectedField; }
 protected void setProtectedField(int v) { protectedField = v; }

 public int getPublicField() { return publicField; }
 public void setPublicField(int v) { publicField = v; }
}

/*
Key points:
- privateField → only within this class.
- packageField → accessible in same package.
- protectedField → same package + subclasses in other packages.
- publicField → everywhere.
- Matching access for getters/setters.
*/

