package com.day4.declarationaccessmodifiers;



/*
Q187. Write a class that implements Comparable<T> and sort an array/list of objects 
using Arrays.sort/Collections.sort.
*/

import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

// ✅ Class implementing Comparable
class Student implements Comparable<Student> {
    String name;
    int marks;

    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    @Override
    public int compareTo(Student other) {
        // Sort by marks ascending
        return this.marks - other.marks;
    }

    @Override
    public String toString() {
        return name + "(" + marks + ")";
    }
}

public class Q187ComparableDemo {
    public static void main(String[] args) {
        // Array of students
        Student[] arr = {
            new Student("Alice", 85),
            new Student("Bob", 92),
            new Student("Charlie", 78)
        };

        // Sort array
        Arrays.sort(arr);
        System.out.println("Sorted Array: " + Arrays.toString(arr));

        // List of students
        List<Student> list = new ArrayList<>();
        list.add(new Student("Dave", 88));
        list.add(new Student("Eve", 79));
        list.add(new Student("Frank", 95));

        // Sort list
        Collections.sort(list);
        System.out.println("Sorted List: " + list);
    }
}

/*
Key Points:
1. Implement Comparable<T> and override compareTo() to define natural ordering.
2. Arrays.sort() and Collections.sort() use compareTo() for sorting.
3. toString() overridden for readable output.

Output:
Sorted Array: [Charlie(78), Alice(85), Bob(92)]
Sorted List: [Eve(79), Dave(88), Frank(95)]
*/
