package LabAssignment3;
import java.util.Scanner;

//User-defined exception class
class InvalidDateException extends Exception {
public InvalidDateException(String message) {
   super(message);
}
}

class MyDate {
private int day, month, year;

// Constructor
public MyDate(int day, int month, int year) throws InvalidDateException {
   if (!isValidDate(day, month, year)) {
       throw new InvalidDateException("Invalid Date: " + day + "/" + month + "/" + year);
   }
   this.day = day;
   this.month = month;
   this.year = year;
}

// Method to validate date
private boolean isValidDate(int day, int month, int year) {
   if (month < 1 || month > 12) return false;

   if (day < 1) return false;

   int maxDays = daysInMonth(month, year);
   return day <= maxDays;
}

// Helper method to get days in a month considering leap years
private int daysInMonth(int month, int year) {
   switch (month) {
       case 1: case 3: case 5: case 7: case 8: case 10: case 12:
           return 31;
       case 4: case 6: case 9: case 11:
           return 30;
       case 2:
           if (isLeapYear(year)) {
               return 29;
           } else {
               return 28;
           }
       default:
           return 0; // invalid month
   }
}

// Check for leap year
private boolean isLeapYear(int year) {
   // Leap year if divisible by 400 or divisible by 4 but not by 100
   return (year % 400 == 0) || ((year % 4 == 0) && (year % 100 != 0));
}

// Display method
public void display() {
   System.out.printf("Date: %02d/%02d/%04d\n", day, month, year);
}
}

public class Q9 {
public static void main(String[] args) {
   Scanner sc = new Scanner(System.in);

   try {
       System.out.print("Enter date (dd mm yyyy): ");
       int day = sc.nextInt();
       int month = sc.nextInt();
       int year = sc.nextInt();

       MyDate date = new MyDate(day, month, year);
       date.display();

   } catch (InvalidDateException e) {
       System.out.println(e.getMessage());
   } catch (Exception e) {
       System.out.println("Invalid input format.");
   } finally {
       sc.close();
   }
}
}