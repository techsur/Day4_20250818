package com.day4.declarationaccessmodifiers.q175.pkg2;

import com.day4.declarationaccessmodifiers.q175.pkg1.Base;

public class Sub extends Base {
 public static void main(String[] args) {
     Sub s = new Sub();

     // ✅ Allowed: subclass can call inherited protected method
     s.showMessage();  
     // Output: Hello from Base (protected method)

     // ❌ Not allowed: cannot call protected method using Base reference directly
     // Base b = new Base();
     // b.showMessage(); // Compile-time error
 }
}

/*
Key points:
- Sub extends Base → inherits protected `showMessage()`.
- Allowed: call via subclass object (`s.showMessage()`).
- Not allowed: call via Base reference (uncomment lines → compile error).
*/