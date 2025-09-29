package LabAssignment3;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;
import java.util.Scanner;

public class Q8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        int[] numbers = new int[10];
        boolean loaded = false;

        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1. Load");
            System.out.println("2. Save");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    // Generate 10 random two-digit numbers (10 to 99)
                    for (int i = 0; i < 10; i++) {
                        numbers[i] = random.nextInt(90) + 10; // 10 to 99
                    }
                    System.out.println("Generated numbers:");
                    for (int num : numbers) {
                        System.out.print(num + " ");
                    }
                    System.out.println();
                    loaded = true;
                    break;

                case 2:
                    if (!loaded) {
                        System.out.println("Please load numbers first (option 1).");
                    } else {
                        try (BufferedWriter bw = new BufferedWriter(new FileWriter("number.txt"))) {
                            for (int num : numbers) {
                                bw.write(num + "\n");
                            }
                            System.out.println("Numbers saved to number.txt successfully.");
                        } catch (IOException e) {
                            System.out.println("Error saving to file.");
                            e.printStackTrace();
                        }
                    }
                    break;

                case 3:
                    System.out.println("Exiting program. Goodbye!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
}