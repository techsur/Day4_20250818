package com.day4.declarationaccessmodifiers.q177;

public class MainTest {
    public static void main(String[] args) {
        FinalBase obj = new FinalBase();
        obj.show();  // Output: Inside FinalBase
    }
}

/*
Output (if AttemptedExtension not compiled):
Inside FinalBase
*/