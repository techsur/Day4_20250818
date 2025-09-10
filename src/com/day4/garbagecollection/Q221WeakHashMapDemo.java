package com.day4.garbagecollection;

import java.util.WeakHashMap;

public class Q221WeakHashMapDemo {

 public static void main(String[] args) {
     // Create a WeakHashMap to store weak references
     WeakHashMap<MyObject, String> weakMap = new WeakHashMap<>();

     // Create an object and add it to the WeakHashMap
     MyObject key1 = new MyObject("Key 1");
     weakMap.put(key1, "Value 1");

     // Create another object and add it to the WeakHashMap
     MyObject key2 = new MyObject("Key 2");
     weakMap.put(key2, "Value 2");

     // Print initial map size
     System.out.println("Initial map size: " + weakMap.size());

     // Nullify the strong references to the keys
     key1 = null;
     key2 = null;

     // Suggest garbage collection
     System.gc();

     // Give the GC some time to run
     try {
         Thread.sleep(1000); // Wait for garbage collection to possibly run
     } catch (InterruptedException e) {
         e.printStackTrace();
     }

     // Print the map size after garbage collection
     System.out.println("Map size after GC: " + weakMap.size());
 }

 // MyObject class representing an object to be used as a weak reference key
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
