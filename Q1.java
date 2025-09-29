package LabAssignment3;

import java.util.Scanner;
import java.util.TreeSet;
public class Q1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // TreeSet stores unique elements in sorted order
        TreeSet<Integer> numbers = new TreeSet<>();

        System.out.print("Enter number of integers (n): ");
        int n = sc.nextInt();

        System.out.println("Enter " + n + " integers:");

        for (int i = 0; i < n; i++) {
            int num = sc.nextInt();
            if (!numbers.add(num)) {
                System.out.println(num + " is a duplicate and won't be added.");
            }
        }

        System.out.println("\nSorted unique elements:");
        for (int num : numbers) {
            System.out.print(num + " ");
        }
        System.out.println();

        // Search for an element
        System.out.print("\nEnter an element to search: ");
        int key = sc.nextInt();

        if (numbers.contains(key)) {
            System.out.println(key + " is found in the collection.");
        } else {
            System.out.println(key + " is NOT found in the collection.");
        }

        sc.close();
    }
}