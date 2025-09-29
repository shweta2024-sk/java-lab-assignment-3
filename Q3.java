package LabAssignment3;

import java.util.Scanner;

//User-defined exception class
class NumberIsZeroException extends Exception {
public NumberIsZeroException(String message) {
   super(message);
}
}

public class Q3 {
// Method to check if number is prime
static boolean isPrime(int num) {
   if (num <= 1) return false;
   for (int i = 2; i <= Math.sqrt(num); i++) {
       if (num % i == 0)
           return false;
   }
   return true;
}

public static void main(String[] args) {
   Scanner sc = new Scanner(System.in);

   System.out.print("Enter a number: ");
   int number = sc.nextInt();

   try {
       if (number == 0) {
           throw new NumberIsZeroException("Number is 0");
       }

       if (isPrime(number)) {
           System.out.println(number + " is a prime number.");
       } else {
           System.out.println(number + " is NOT a prime number.");
       }

   } catch (NumberIsZeroException e) {
       System.out.println("Exception caught: " + e.getMessage());
   }

   sc.close();
}
}