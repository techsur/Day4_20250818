package com.day4.mixed;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

// Define an interface
interface FileReaderInterface {
    // Method that may throw a checked exception (IOException)
    void readFile(String fileName) throws IOException;
}

// Implementation of the interface
class FileReaderImpl implements FileReaderInterface {
    @Override
    public void readFile(String fileName) throws IOException {
        // Use try-with-resources to ensure resources are closed after use
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            // Handle the exception within the method if necessary
            System.out.println("Error reading file: " + e.getMessage());
            throw e;  // Rethrow the exception to be handled by the caller
        }
    }
}

public class Q239InterfaceWithCheckedException {

    public static void main(String[] args) {
        // Create an interface reference and use the implemented class
        FileReaderInterface fileReader = new FileReaderImpl();

        // Try calling the readFile method and handle the exception
        try {
            fileReader.readFile("sample.txt");  // Replace with a valid file path
        } catch (IOException e) {
            // Handle the checked exception thrown by the method
            System.out.println("Exception caught in main: " + e.getMessage());
        }
    }
}

/*
Expected Output:

If the file "sample.txt" exists and contains text, it will print the content line by line:
Line 1 of the file
Line 2 of the file
...

If the file doesn't exist or there's another IOException, the output will be:
Error reading file: <specific error message>
Exception caught in main: <specific error message>

Key Points:
1. **Interface with a Method that Throws a Checked Exception**: The `readFile()` method in `FileReaderInterface` declares that it throws a `IOException`, a checked exception.
2. **Try-with-Resources**: The `BufferedReader` is used in a try-with-resources block, ensuring that the resource is automatically closed after use, preventing potential memory leaks.
3. **Handling Checked Exceptions**: Since `readFile()` throws a checked exception, we handle it using a `try-catch` block in the calling method (in this case, `main()`).
4. **Rethrowing Exceptions**: Inside the `readFile()` method, the exception is caught, logged, and then rethrown to be handled by the caller.
5. **Checked Exceptions**: `IOException` is a checked exception, meaning it must either be caught or declared to be thrown, as done here in the method signature.

Note: Make sure to replace `"sample.txt"` with an actual path to a file on your system to test this functionality.
*/
