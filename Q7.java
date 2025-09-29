package LabAssignment3;

import java.io.*;
import java.util.Scanner;

class Customer {
    int c_id;
    String cname;
    String address;
    String mobile_no;

    public Customer(int c_id, String cname, String address, String mobile_no) {
        this.c_id = c_id;
        this.cname = cname;
        this.address = address;
        this.mobile_no = mobile_no;
    }
}

public class Q7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String filename = "customers.dat";

        try (DataOutputStream dos = new DataOutputStream(new FileOutputStream(filename))) {
            System.out.print("Enter number of customers: ");
            int n = sc.nextInt();
            sc.nextLine(); // consume newline

            // Accept and write customer details
            for (int i = 0; i < n; i++) {
                System.out.println("\nEnter details for customer " + (i + 1) + ":");
                System.out.print("Customer ID: ");
                int c_id = sc.nextInt();
                sc.nextLine(); // consume newline

                System.out.print("Customer Name: ");
                String cname = sc.nextLine();

                System.out.print("Address: ");
                String address = sc.nextLine();

                System.out.print("Mobile Number: ");
                String mobile_no = sc.nextLine();

                // Write details to file
                dos.writeInt(c_id);
                dos.writeUTF(cname);
                dos.writeUTF(address);
                dos.writeUTF(mobile_no);
            }

            System.out.println("\nCustomer details saved to file successfully.");
        } catch (IOException e) {
            System.out.println("Error writing to file.");
            e.printStackTrace();
        }

        // Now, read and display details from file
        try (DataInputStream dis = new DataInputStream(new FileInputStream(filename))) {
            System.out.println("\nReading customer details from file:");

            while (true) {
                // Read details in the same order as written
                int c_id = dis.readInt();
                String cname = dis.readUTF();
                String address = dis.readUTF();
                String mobile_no = dis.readUTF();

                System.out.println("---------------------------");
                System.out.println("Customer ID: " + c_id);
                System.out.println("Customer Name: " + cname);
                System.out.println("Address: " + address);
                System.out.println("Mobile Number: " + mobile_no);
            }
        } catch (EOFException eof) {
            // End of file reached
            System.out.println("\nAll customer details read successfully.");
        } catch (IOException e) {
            System.out.println("Error reading from file.");
            e.printStackTrace();
        }

        sc.close();
    }
}