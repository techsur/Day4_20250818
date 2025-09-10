package com.day4.exceptionhandling;



//204. Implement a `parseDate(String s)` that throws `ParseException` (checked) and show caller handling or declaring `throws`.


import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Q204ParseDateDemo {

 public static void main(String[] args) {
     // Valid date string
     String validDate = "2025-08-20";
     // Invalid date string
     String invalidDate = "2025-13-40";

     // Call method with valid date (exception will not be thrown)
     try {
         Date date = parseDate(validDate);
         System.out.println("Parsed date: " + date);
     } catch (ParseException e) {
         // Caller handles ParseException
         System.out.println("Caught exception: " + e.getMessage());
     }

     // Call method with invalid date (ParseException will be thrown)
     try {
         Date date = parseDate(invalidDate);
         System.out.println("Parsed date: " + date);
     } catch (ParseException e) {
         // Caller handles ParseException
         System.out.println("Caught exception: " + e.getMessage());
     }
 }

 /**
  * This method parses a date string and throws ParseException if the date format is invalid.
  * @param s The date string to be parsed.
  * @return Date object if the string is in valid format.
  * @throws ParseException if the string cannot be parsed into a date.
  */
 public static Date parseDate(String s) throws ParseException {
     SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

     // Try to parse the date
     Date date = dateFormat.parse(s);

     // If the date string is invalid (e.g., "2025-13-40"), ParseException will be thrown
     return date;
 }
}

//Expected output:
//Parsed date: Wed Aug 20 00:00:00 UTC 2025
//Caught exception: Unparseable date: "2025-13-40"
