/**
 *  Java program to remove elements from LinkedHashSet.
 */

package com.mycollections;

import java.util.LinkedHashSet;

/**
 *  Main class.
 */
public class Main {

    // Main method to run java program.
    public static void main(String[] args) {

        // Creating an empty LinkedHashSet.
        LinkedHashSet<String> mySet = new LinkedHashSet<>();

        // Adding elements to mySet.
        mySet.add("London");
        mySet.add("Stuttgart");
        mySet.add("Mannheim");
        mySet.add("Dublin");
        mySet.add("New York");
        mySet.add("Birma");
        mySet.add("Tokyo");

        // Printing mySet to console.
        System.out.println(mySet); // Output: [London, Stuttgart, Mannheim, Dublin, New York, Birma, Tokyo]

        // Removing element New York.
        mySet.remove("New York");

        // Printing mySet after removal to console.
        System.out.println(mySet); // Output: [London, Stuttgart, Mannheim, Dublin, Birma, Tokyo]

        // Checking if element New York is still in mySet. Printing false if not.
        System.out.println(mySet.contains("New York")); // Output: false

    }
}