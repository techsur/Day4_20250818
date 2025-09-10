package com.day4.mixed;


import java.lang.ref.WeakReference;

public class Q238GCWeakReferenceDemo {

    // Class representing the object that is being referenced
    static class DemoObject {
        String name;

        DemoObject(String name) {
            this.name = name;
        }

        // Finalize method is called when the object is garbage collected
        @Override
        protected void finalize() throws Throwable {
            super.finalize();
            System.out.println(name + " is being garbage collected!");
        }
    }

    public static void main(String[] args) throws InterruptedException {
        // Step 1: Create an object with a strong reference
        DemoObject demoObject = new DemoObject("DemoObject");

        // Step 2: Create a WeakReference to the object
        WeakReference<DemoObject> weakReference = new WeakReference<>(demoObject);

        // Step 3: Background thread that monitors the WeakReference
        Thread backgroundThread = new Thread(() -> {
            while (true) {
                // Try to get the object from the weak reference
                DemoObject objectFromWeakRef = weakReference.get();

                // If the object has been garbage collected, weak reference will return null
                if (objectFromWeakRef == null) {
                    System.out.println("The object has been garbage collected!");
                    break; // Exit once the object is collected
                } else {
                    try {
                        Thread.sleep(100); // Check every 100 ms
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        });

        backgroundThread.start();

        // Step 4: Main thread: nullify the strong reference and call System.gc()
        System.out.println("Main thread nullifying the strong reference and calling System.gc()");
        demoObject = null;

        // Force garbage collection
        System.gc();

        // Wait for the background thread to detect the object has been collected
        backgroundThread.join();
    }
}

/*
Expected Output:

Main thread nullifying the strong reference and calling System.gc()
DemoObject is being garbage collected!
The object has been garbage collected!

Key Points:
1. **WeakReference**: Used to hold a reference to an object that does not prevent garbage collection. When the object is no longer strongly reachable, it can be collected.
2. **Garbage Collection**: The `System.gc()` call requests garbage collection but does not guarantee that it will run immediately. In this case, it triggers the collection of the `DemoObject`.
3. **Concurrency**: A background thread continuously checks if the object is still alive by using the weak reference. Once the object is collected, the background thread detects this and exits.
4. **Finalize Method**: The `finalize()` method is called just before the object is garbage collected, and is used here to print a message indicating the object is being collected.
5. **Expected Behavior**: Once the strong reference is nullified and garbage collection is triggered, the object is collected, and the background thread detects this change.

Note: The `finalize()` method is deprecated in Java 9 and beyond. This example uses it for demonstration purposes.
*/
