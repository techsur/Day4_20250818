package com.day4.mixed;

import java.io.*;

public class Q242AssertDuringDeserialization implements Serializable {

    private static final long serialVersionUID = 1L;
    
    private String name;
    private int age;

    // Constructor to initialize the object
    public Q242AssertDuringDeserialization(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Custom readObject method to perform assertions during deserialization
    private void readObject(ObjectInputStream ois) throws IOException, ClassNotFoundException {
        ois.defaultReadObject();  // Perform default deserialization

        // Validate state using assertions after deserialization
        assert name != null : "Name should not be null!";
        assert age >= 0 : "Age should be non-negative!";
    }

    @Override
    public String toString() {
        return "Q242AssertDuringDeserialization { name='" + name + "', age=" + age + " }";
    }

    public static void main(String[] args) {
        // Create an object to serialize
        Q242AssertDuringDeserialization originalObject = new Q242AssertDuringDeserialization("John", 30);

        // Serialize the object to a file
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("test.ser"))) {
            oos.writeObject(originalObject);
            System.out.println("Object serialized successfully.");
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Deserialize the object and check assertions
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("test.ser"))) {
            Q242AssertDuringDeserialization deserializedObject = (Q242AssertDuringDeserialization) ois.readObject();
            System.out.println("Object deserialized: " + deserializedObject);
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}

/*
Expected Behavior with Assertions Enabled (-ea):

1. If the assertions are enabled using `-ea` (run with `java -ea Q242AssertDuringDeserialization`), the object will be deserialized, and the assertions will be checked.
2. If any assertion fails, it will throw an `AssertionError`, and the program will terminate with an error message.
   Example if assertions fail:
   - If `name` is null: `AssertionError: Name should not be null!`
   - If `age` is negative: `AssertionError: Age should be non-negative!`

Expected Output:
- If no assertions fail, it will show:
*/