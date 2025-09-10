package com.day4.garbagecollection;

//222. Implement a cache using `WeakReference` for values; 
//put some objects, drop strong refs, call `System.gc()`, and show some entries cleared.


import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

public class Q222WeakReferenceCacheDemo {

 public static void main(String[] args) {
     // Create a cache that holds weak references to objects
     Cache cache = new Cache();

     // Create objects to store in the cache
     MyObject obj1 = new MyObject("Object 1");
     MyObject obj2 = new MyObject("Object 2");

     // Put objects into the cache (using weak references)
     cache.put("key1", obj1);
     cache.put("key2", obj2);

     // Print the cache size before nullifying references
     System.out.println("Cache size before nullifying references: " + cache.size());

     // Nullify the strong references to the objects (objects are now eligible for GC)
     obj1 = null;
     obj2 = null;

     // Suggest garbage collection
     System.gc();

     // Give GC some time to run
     try {
         Thread.sleep(1000); // Wait for garbage collection to possibly run
     } catch (InterruptedException e) {
         e.printStackTrace();
     }

     // Print the cache size after GC and observe if some entries are cleared
     System.out.println("Cache size after GC: " + cache.size());
 }

 // Cache class that uses weak references to store values
 static class Cache {
     // Map to store weak references to the values
     private Map<String, WeakReference<MyObject>> cache = new HashMap<>();

     // Method to put a key-value pair in the cache
     public void put(String key, MyObject value) {
         cache.put(key, new WeakReference<>(value));
     }

     // Method to get the value for a given key (returns null if the object has been garbage collected)
     public MyObject get(String key) {
         WeakReference<MyObject> weakRef = cache.get(key);
         if (weakRef != null) {
             return weakRef.get();
         }
         return null; // Return null if the object has been garbage collected
     }

     // Method to get the cache size
     public int size() {
         // Clean up null references in the cache
         cache.entrySet().removeIf(entry -> entry.getValue().get() == null);
         return cache.size();
     }
 }

 // MyObject class representing an object stored in the cache
 static class MyObject {
     String name;

     // Constructor
     public MyObject(String name) {
         this.name = name;
         System.out.println(name + " created.");
     }

     // Override finalize (optional, for illustrative purposes)
     @Override
     protected void finalize() {
         System.out.println(name + " is being finalized.");
     }
 }
}
