package com.day4.assertions;

//218. Use assertions to validate internal state during iteration: in a linked list traversal, assert that `node != null` before accessing `node.next` 
//(simulate list creation and traversal).


public class Q218LinkedListWithAssertionDemo {

 public static void main(String[] args) {
     // Simulate list creation
     Node head = new Node(1);
     head.next = new Node(2);
     head.next.next = new Node(3);
     head.next.next.next = new Node(4);

     // Traverse the linked list with assertion to check node != null before accessing node.next
     traverseList(head);
 }

 // Method to traverse the linked list and assert that node != null before accessing node.next
 public static void traverseList(Node head) {
     Node current = head;
     
     while (current != null) {
         // Key Point: Assert that the current node is not null before accessing node.next
         assert current != null : "Current node is null! Cannot access next node.";
         
         // Print the current node's value
         System.out.println("Node value: " + current.value);
         
         // Move to the next node
         current = current.next;
     }
 }

 // Node class representing each element in the linked list
 static class Node {
     int value;
     Node next;

     // Constructor to create a node with a value
     Node(int value) {
         this.value = value;
         this.next = null;
     }
 }
}
