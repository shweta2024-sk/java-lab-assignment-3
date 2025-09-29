package LabAssignment3;

import java.util.Hashtable;
import java.util.Scanner;
import java.util.Enumeration;
public class Q2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Hashtable<String, Double> employeeSalary = new Hashtable<>();

        System.out.print("Enter number of employees: ");
        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        // Input employee details
        for (int i = 0; i < n; i++) {
            System.out.print("Enter employee name: ");
            String name = sc.nextLine();
            System.out.print("Enter salary: ");
            double salary = sc.nextDouble();
            sc.nextLine(); // consume newline

            employeeSalary.put(name, salary);
        }

        // Display all employee details
        System.out.println("\nEmployee Details:");
        Enumeration<String> keys = employeeSalary.keys();
        while (keys.hasMoreElements()) {
            String key = keys.nextElement();
            System.out.println("Name: " + key + ", Salary: $" + employeeSalary.get(key));
        }

        // Search for an employee
        System.out.print("\nEnter employee name to search salary: ");
        String searchName = sc.nextLine();

        if (employeeSalary.containsKey(searchName)) {
            System.out.println("Salary of " + searchName + " is $" + employeeSalary.get(searchName));
        } else {
            System.out.println(searchName + " not found in the records.");
        }

        sc.close();
    }
}