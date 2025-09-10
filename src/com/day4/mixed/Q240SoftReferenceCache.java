package com.day4.mixed;

import java.lang.ref.SoftReference;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class Q240SoftReferenceCache {

    // Cache to store SoftReferences
    private Map<Integer, SoftReference<byte[]>> cache = Collections.synchronizedMap(new HashMap<>());

    // Synchronized method to add a value to the cache
    public synchronized void addToCache(int key, byte[] value) {
        cache.put(key, new SoftReference<>(value));
    }

    // Synchronized method to get a value from the cache
    public synchronized byte[] getFromCache(int key) {
        SoftReference<byte[]> softRef = cache.get(key);
        return (softRef != null) ? softRef.get() : null;
    }

    // Method to simulate memory stress
    public void stressMemory(int numberOfObjects) {
        for (int i = 0; i < numberOfObjects; i++) {
            byte[] data = new byte[1024 * 1024]; // 1 MB object
            addToCache(i, data);
            // Printing the cache size periodically to observe the effect
            if (i % 100 == 0) {
                System.out.println("Added " + i + " objects to the cache. Cache size: " + cache.size());
            }
        }
    }

    // Method to print the cache contents and test the soft reference clearing
    public void testCache() throws InterruptedException {
        System.out.println("Starting memory stress...");
        stressMemory(200);  // Start stressing memory by adding 200 objects

        // Let the garbage collector run to observe SoftReference clearing under memory pressure
        System.gc();
        Thread.sleep(2000); // Wait a little to allow the garbage collector to clean up

        System.out.println("Cache after GC: ");
        for (int i = 0; i < 200; i++) {
            byte[] value = getFromCache(i);
            if (value == null) {
                System.out.println("Key " + i + " was cleared by the GC.");
            } else {
                System.out.println("Key " + i + " is still in the cache.");
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Q240SoftReferenceCache cacheDemo = new Q240SoftReferenceCache();
        cacheDemo.testCache();
    }
}

/*
Expected Output:

The memory will be stressed by adding 200 objects, each consuming 1 MB. 
The cache will periodically print its size to track how many objects are added.
After `System.gc()` is called, the garbage collector may reclaim memory, and we will see some of the soft references cleared under memory pressure.

For example:
Added 100 objects to the cache. Cache size: 100
Added 200 objects to the cache. Cache size: 200
Cache after GC: 
Key 0 is still in the cache.
Key 1 is still in the cache.
...
Key 150 is cleared by the GC.
Key 151 is cleared by the GC.
...
*/
