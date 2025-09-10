package com.day4.mixed;

import java.io.*;
import java.lang.reflect.Field;

public class Q234SerializationDemo {

    public static void main(String[] args) {
        // Create an object with private fields
        MyObject originalObject = new MyObject(10, "Valid Object");

        // Serialize the object to a file
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("object.ser"))) {
            out.writeObject(originalObject);
            System.out.println("Object serialized: " + originalObject);
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Deserialize the object from the file
        MyObject deserializedObject = null;
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("object.ser"))) {
            deserializedObject = (MyObject) in.readObject();
            System.out.println("Object deserialized: " + deserializedObject);
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }

        // Simulate access control and the use of private fields
        if (deserializedObject != null) {
            // Access private field using reflection (for demonstration)
            try {
                Field valueField = MyObject.class.getDeclaredField("value");
                valueField.setAccessible(true); // Bypass private access control
                int value = valueField.getInt(deserializedObject);
                System.out.println("Accessed private field 'value' via reflection: " + value);
            } catch (NoSuchFieldException | IllegalAccessException e) {
                e.printStackTrace();
            }
        }
    }

    // MyObject class with private fields
    static class MyObject implements Serializable {
        private int value;
        private String name;

        // Constructor
        public MyObject(int value, String name) {
            this.value = value;
            this.name = name;
            // Invariant: value must always be positive
            if (value <= 0) {
                throw new IllegalArgumentException("Value must be positive");
            }
        }

        // Custom readObject method to restore invariants
        private void readObject(ObjectInputStream ois) throws IOException, ClassNotFoundException {
            // Default deserialization process
            ois.defaultReadObject();

            // Restore invariants after deserialization
            if (value <= 0) {
                throw new IllegalArgumentException("Value must be positive after deserialization");
            }
        }

        @Override
        public String toString() {
            return "MyObject{value=" + value + ", name='" + name + "'}";
        }
    }
}
