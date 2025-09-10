package com.day4.declarationaccessmodifiers.q188.pvt;


//✅ Public factory class to allow outside access
public class SecretFactory {
public static SecretClass createInstance() {
 return new SecretClass(); // Only accessible here
}
}