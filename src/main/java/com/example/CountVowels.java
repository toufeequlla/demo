package com.example;

public class CountVowels {
    /**
     * CONCEPT: String iteration + character checking
     * Vowels: a, e, i, o, u (handle uppercase too)
     * 
     * WHY: Tests:
     * - String.charAt() method
     * - Character comparison
     * - Case handling
     */
    public static int countVowels(String str) {
        int count = 0;
        str = str.toLowerCase(); // Handle both HELLO and hello
        
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println("Vowels in 'Hello World': " + countVowels("Hello World")); // 3
        System.out.println("Vowels in 'JAVA': " + countVowels("JAVA"));               // 2
        System.out.println("Vowels in 'Playwright': " + countVowels("Playwright"));   // 2
        System.out.println("Vowels in 'aeio': " + countVowels("aeio"));               // 4
    }
}
