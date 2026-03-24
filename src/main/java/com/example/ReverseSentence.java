package com.example;

public class ReverseSentence {
    /**
     * CONCEPT: Array manipulation with spaces
     * Input:  "Hello World from Java"
     * Output: "Java from World Hello"
     * 
     * WHY: Tests if you understand:
     * - String.split() method
     * - Arrays and their properties (length, indexing)
     * - Loop direction (reverse iteration)
     * - String concatenation
     */
    public static String reverseSentence(String sentence) {
        // STEP 1: Split sentence into words array
        String[] words = sentence.split(" ");
        
        // STEP 2: Start from last word, go backwards
        String result = "";
        for (int i = words.length - 1; i >= 0; i--) {
            result = result + words[i];
            // Add space between words, but NOT after last word
            if (i != 0) {
                result = result + " ";
            }
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(reverseSentence("Hello World from Java"));
        // Expected: "Java from World Hello"
        
        System.out.println(reverseSentence("Live your best life"));
        // Expected: "life best your Live"
        
        // Edge case: single word
        System.out.println(reverseSentence("Playwright"));
        // Expected: "Playwright"
    }
}
