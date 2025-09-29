package LabAssignment3;

import java.util.Scanner;

//User-defined exception class
class InvalidNameException extends Exception {
public InvalidNameException(String message) {
   super(message);
}
}

public class Q6{
// Method to validate doctor name
public static void validateDoctorName(String name) throws InvalidNameException {
   // Regex: only letters (a-z, A-Z) and spaces allowed
   if (!name.matches("[a-zA-Z ]+")) {
       throw new InvalidNameException("Name is Invalid");
   }
}

public static void main(String[] args) {
   Scanner sc = new Scanner(System.in);
   System.out.print("Enter Doctor Name: ");
   String doctorName = sc.nextLine();

   try {
       validateDoctorName(doctorName);
       System.out.println("Doctor Name is valid: " + doctorName);
   } catch (InvalidNameException e) {
       System.out.println(e.getMessage());
   }

   sc.close();
}
}