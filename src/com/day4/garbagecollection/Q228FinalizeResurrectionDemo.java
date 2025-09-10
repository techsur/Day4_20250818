package com.day4.garbagecollection;

//228. Write a class with a `finalize()` that resurrects the object by assigning `this` to a static field; 

//then null that static field and call `System.gc()` again to show `finalize()` invoked only once.

public class Q228FinalizeResurrectionDemo {

	// Static field to hold the resurrected object
	private static MyObject resurrectedObject = null;

	public static void main(String[] args) {
		// Create the object that will be resurrected
		MyObject obj = new MyObject("MyObject");

		// Set the static field to the object in finalize()
		obj = null; // Nullify the reference, making it eligible for GC

		// Suggest garbage collection
		System.gc();

		// Wait for the garbage collection to possibly run
		try {
			Thread.sleep(1000); // Allow time for GC to run
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		// Print the status after the first garbage collection cycle
		System.out.println("\nAfter first garbage collection:");
		System.out.println("Resurrected object: " + resurrectedObject);

		// Nullify the static field and invoke garbage collection again
		resurrectedObject = null;
		System.gc();

		// Wait for the garbage collection to possibly run again
		try {
			Thread.sleep(1000); // Allow time for GC to run again
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		// Print the status after the second garbage collection cycle
		System.out.println("\nAfter second garbage collection:");
		System.out.println("Resurrected object: " + resurrectedObject);
	}

	// MyObject class with a finalize() method to demonstrate resurrection
	static class MyObject {
		String name;

		// Constructor
		public MyObject(String name) {
			this.name = name;
			System.out.println(name + " created.");
		}

		/*
		 * // Finalize method that attempts to resurrect the object
		 * 
		 * @Override protected void finalize() {
		 * System.out.println("finalize() called for " + name); // Resurrect the object
		 * by assigning it to the static field resurrectedObject = this; }
		 * 
		 * // Override finalize() to show when object is being finalized (used for //
		 * illustration purposes)
		 * 
		 * @Override protected void finalize() { System.out.println(name +
		 * " is being finalized."); }
		 */
	}
}
