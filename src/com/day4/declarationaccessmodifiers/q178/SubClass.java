package com.day4.declarationaccessmodifiers.q178;

class SubClass extends SuperClass {
    // ❌ Compilation error if we try to override:
    /*
    @Override
    public void display() {
        System.out.println("Trying to override final method");
    }
    */

    // Allowed: we can define new methods, just not override 'final' ones
    public void extraMethod() {
        System.out.println("Extra method in SubClass");
    }
}

/*
Compilation error if override attempted:
SubClass.java:7: error: display() in SubClass cannot override display() in SuperClass
    public void display() {
                ^
  overridden method is final
1 error
*/