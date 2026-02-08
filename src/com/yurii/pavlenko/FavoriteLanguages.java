package com.yurii.pavlenko;

import java.util.Arrays;

/**
 * FavoriteLanguages: Demonstrates array capacity verification.
 * Shows how to access the 'length' property of a String array
 * after populating it with identical values.
 */
public class FavoriteLanguages {
    public static void main(String[] args) {
        // Create a string array with capacity for 3 names
        String[] favoriteLanguages = new String[3];

        // Fill each cell with "Java" to show appreciation
        favoriteLanguages[0] = "Java";
        favoriteLanguages[1] = "Java";
        favoriteLanguages[2] = "Java";

        // Verify and display the size of the list using .length
        int listSize = favoriteLanguages.length;
        System.out.println("Number of favorite languages: " + listSize);
        System.out.println("My Favorite Languages List: " + Arrays.toString(favoriteLanguages));
    }
}