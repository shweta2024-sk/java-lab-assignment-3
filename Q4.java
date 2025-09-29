package LabAssignment3;


import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Q4 {



    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Usage: java Q4 <filename>");
            return;
        }

        String filename = args[0];
        int charCount = 0;
        int lineCount = 0;
        int wordCount = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;

            while ((line = reader.readLine()) != null) {
                lineCount++;

                // Count characters including spaces
                charCount += line.length();

                // Split line into words using whitespace as delimiter
                String[] words = line.trim().split("\\s+");
                // Handle case when line is empty
                if (words.length == 1 && words[0].isEmpty()) {
                    // no words in this line
                } else {
                    wordCount += words.length;
                }
            }

            System.out.println("Lines: " + lineCount);
            System.out.println("Words: " + wordCount);
            System.out.println("Characters: " + charCount);

        } catch (IOException e) {
            System.out.println("An error occurred while reading the file.");
            e.printStackTrace();
        }
    }
}