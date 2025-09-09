package com.kprit.tns.backend.collectionframework;

import java.util.ArrayList;

public class ArrayListDemo {
    public static void main(String[] args) {
        // Create an ArrayList
        ArrayList<String> color = new ArrayList<>();

        // Add elements
        color.add("Red");
        color.add("Green");
        color.add("Blue");
        color.add("White");

        System.out.println("colors List: " + color);

        // Access element
        System.out.println("First color: " + color.get(0));

        // Modify element
        color.set(1, "Blcak");
        System.out.println("After Update: " + color);

        // Remove element
        color.remove("Blue");
        System.out.println("After Removing Blue: " + color);

        // Check if list contains a value
        System.out.println("Contains Red? " + color.contains("Red"));

        // Size of list
        System.out.println("Size of List: " + color.size());

        // Iterate using for-each loop
        System.out.println("\nIterating through list:");
        for (String color1 : color) {
            System.out.println(color1);
        }
    }
}
