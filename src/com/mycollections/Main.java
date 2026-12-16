/**
 *  Java program to store the numbers in Vector collection and print them natural and sorted order ways.
 */

package com.mycollections;

import java.util.Vector;

/**
 *  Main class.
 */
public class Main {

    // JVM entry point.
    public static void main(String[] args) {

        // Create.
        Vector<Integer> numbers = new Vector<>();

        // Add.
        numbers.add(1);
        numbers.add(7);
        numbers.add(3);
        numbers.add(2);
        numbers.add(6);
        numbers.add(5);
        numbers.add(4);

        // Read.
        System.out.println(numbers); // Output: [1, 7, 3, 2, 6, 5, 4]

        // Update.
        numbers.add(0);
        numbers.add(8);

        // Display sorted.
        numbers.stream().sorted().forEach((num) -> System.out.print(num.toString().concat(" "))); 
                                                                            // Output: 0 1 2 3 4 5 6 7 8 

        // Clear.
        numbers.clear();
    }
}
