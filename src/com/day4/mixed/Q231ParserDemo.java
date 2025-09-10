package com.day4.mixed;

//231. Create an interface `Parser<T>` whose `parse(String s)` method **declares** `throws ParseException`.
//Implement a class that implements `Parser<Date>` and demonstrates the `throws` handling in the caller.


import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

//Define the Parser interface with a method that declares throws ParseException
interface Parser<T> {
 T parse(String s) throws ParseException;
}

//Implement Parser for Date type
class DateParser implements Parser<Date> {
 // Parse a string into a Date object
 @Override
 public Date parse(String s) throws ParseException {
     // Define a date format for parsing
     SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
     
     // Attempt to parse the string into a Date object
     return sdf.parse(s);
 }
}

public class Q231ParserDemo {
 public static void main(String[] args) {
     // Create an instance of DateParser
     Parser<Date> dateParser = new DateParser();

     // Example valid date string
     String validDate = "2023-08-01";
     
     try {
         // Try parsing the valid date string
         Date parsedDate = dateParser.parse(validDate);
         System.out.println("Parsed date: " + parsedDate);
     } catch (ParseException e) {
         // Handle the exception if parsing fails
         System.out.println("Failed to parse date: " + e.getMessage());
     }

     // Example invalid date string
     String invalidDate = "2023-08-32"; // Invalid day in the month

     try {
         // Try parsing the invalid date string
         Date parsedDate = dateParser.parse(invalidDate);
         System.out.println("Parsed date: " + parsedDate);
     } catch (ParseException e) {
         // Handle the exception if parsing fails
         System.out.println("Failed to parse date: " + e.getMessage());
     }
 }
}
