package com.day4.declarationaccessmodifiers.q188.test;

import com.day4.declarationaccessmodifiers.q188.pvt.SecretFactory;

public class Q188FactoryDemo {
	public static void main(String[] args) {
		// SecretClass obj = new SecretClass(); // ❌ Compilation error (constructor not
		// visible)

		// ✅ Use factory method to get instance

		//SecretClass obj = SecretFactory.createInstance();
		//obj.reveal();

	}
}

/*
 * Key Points: 1. SecretClass is package-private → cannot be accessed directly
 * outside its package. 2. Constructor is package-private → new SecretClass()
 * fails outside package. 3. Public factory method in another public class
 * allows controlled access. 4. Factory pattern can expose objects while keeping
 * class/package encapsulated.
 * 
 * Output: SecretClass constructor called SecretClass reveal method
 */
