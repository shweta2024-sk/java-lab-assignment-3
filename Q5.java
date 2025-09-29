package LabAssignment3;
import java.util.LinkedList;
import java.util.Iterator;
import java.util.ListIterator;

public class Q5 {
    public static void main(String[] args) {
        // Construct linked list with initial colors
        LinkedList<String> colors = new LinkedList<>();
        colors.add("red");
        colors.add("blue");
        colors.add("yellow");
        colors.add("orange");

        // i. Display the contents of the List using an Iterator
        System.out.println("Contents of the list (using Iterator):");
        Iterator<String> iterator = colors.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }

        // ii. Display the contents of the List in reverse order using a ListIterator
        System.out.println("\nContents of the list in reverse order (using ListIterator):");
        ListIterator<String> listIterator = colors.listIterator(colors.size());
        while (listIterator.hasPrevious()) {
            System.out.println(listIterator.previous());
        }

        // iii. Create another list with pink and green
        LinkedList<String> newColors = new LinkedList<>();
        newColors.add("pink");
        newColors.add("green");

        // Find the position to insert (between blue and yellow)
        int insertIndex = colors.indexOf("yellow");

        // Insert elements of newColors between blue and yellow
        colors.addAll(insertIndex, newColors);

        // Display the updated list
        System.out.println("\nUpdated list after inserting pink and green between blue and yellow:");
        for (String color : colors) {
            System.out.println(color);
        }
    }
}