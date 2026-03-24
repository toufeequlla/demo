package com.example;

/**
 * COMPREHENSIVE INTERVIEW PRACTICE
 * Combines ALL concepts from your programs:
 * 1. Nested loops (duplicates)
 * 2. String manipulation (palindrome, vowels)
 * 3. Two-pointer technique
 * 4. Modulo operator (FizzBuzz)
 * 5. Conditionals (if/else, &&, ||)
 * 6. Array reversal
 * 7. Finding max/min
 */

public class InterviewPractice {
    
    // ============ CONCEPT 1: Find Duplicates (Nested Loops) ============
    public static void findDuplicates(int[] arr) {
        System.out.println("\n=== DUPLICATES (Nested Loops) ===");
        
        for (int i = 0; i < arr.length; i++) {
            int count = 1;  // Start with 1 (the element itself)
            
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    count++;
                }
            }
            
            // Print only first occurrence
            if (count > 1 && (i == 0 || arr[i] != arr[i-1])) {
                System.out.println(arr[i] + " appears " + count + " times");
            }
        }
    }
    
    // ============ CONCEPT 2: Find Maximum (Conditional) ============
    public static int findMax(int[] arr) {
        System.out.println("\n=== MAXIMUM NUMBER ===");
        
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        System.out.println("Maximum: " + max);
        return max;
    }
    
    // ============ CONCEPT 3: Count Vowels (String Manipulation) ============
    public static void countVowels(String str) {
        System.out.println("\n=== VOWEL COUNT ===");
        
        str = str.toLowerCase();
        int count = 0;
        
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                count++;
            }
        }
        System.out.println("String: \"" + str + "\"");
        System.out.println("Vowels: " + count);
    }
    
    // ============ CONCEPT 4: Check Palindrome (Two-Pointer Technique) ============
    public static boolean isPalindrome(String str) {
        System.out.println("\n=== PALINDROME CHECK ===");
        
        str = str.toLowerCase().replaceAll("[^a-z]", "");  // Remove non-letters
        
        int left = 0;
        int right = str.length() - 1;
        
        // Two-pointer: move from both ends
        while (left < right) {
            if (str.charAt(left) != str.charAt(right)) {
                System.out.println("\"" + str + "\" is NOT a palindrome");
                return false;
            }
            left++;
            right--;
        }
        
        System.out.println("\"" + str + "\" IS a palindrome");
        return true;
    }
    
    // ============ CONCEPT 5: Reverse Array (Array Manipulation) ============
    public static void reverseArray(int[] arr) {
        System.out.println("\n=== REVERSE ARRAY ===");
        
        int left = 0;
        int right = arr.length - 1;
        
        // Swap from both ends
        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
        
        System.out.print("Reversed: ");
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
    
    // ============ CONCEPT 6: FizzBuzz Pattern (Modulo & Conditionals) ============
    public static void fizzBuzz(int limit) {
        System.out.println("\n=== FIZZBUZZ (1 to " + limit + ") ===");
        
        for (int i = 1; i <= limit; i++) {
            // CHECK MOST SPECIFIC FIRST (order matters!)
            if (i % 15 == 0) {
                System.out.print("FizzBuzz ");
            } else if (i % 3 == 0) {
                System.out.print("Fizz ");
            } else if (i % 5 == 0) {
                System.out.print("Buzz ");
            } else {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }
    
    // ============ CONCEPT 7: String Frequency (HashMap-like with nested loops) ============
    public static void stringFrequency(String str) {
        System.out.println("\n=== CHARACTER FREQUENCY ===");
        System.out.println("String: \"" + str + "\"");
        
        str = str.toLowerCase();
        
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (c == ' ') continue;  // Skip spaces
            
            int count = 1;
            for (int j = i + 1; j < str.length(); j++) {
                if (str.charAt(i) == str.charAt(j)) {
                    count++;
                }
            }
            
            if (i == 0 || str.charAt(i) != str.charAt(i-1)) {
                System.out.println(c + " appears " + count + " times");
            }
        }
    }
    
    // ============ CONCEPT 8: Two Sum (Two-Pointer with Sorting Concept) ============
    public static void twoSum(int[] arr, int target) {
        System.out.println("\n=== TWO SUM (Target: " + target + ") ===");
        
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] + arr[j] == target) {
                    System.out.println(arr[i] + " + " + arr[j] + " = " + target);
                }
            }
        }
    }
    
    // ============ MAIN: Test Everything ============
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║  COMPREHENSIVE INTERVIEW PRACTICE      ║");
        System.out.println("║  All 8 Core Concepts Combined         ║");
        System.out.println("╚════════════════════════════════════════╝");
        
        // Test data
        int[] numbers = {5, 2, 8, 2, 9, 5, 1, 5};
        int[] twoSumArr = {2, 7, 11, 15, 3};
        
        // Run all tests
        findDuplicates(numbers.clone());
        findMax(numbers);
        countVowels("Mohamed Toufeeq");
        isPalindrome("A man a plan a canal Panama");
        reverseArray(numbers.clone());
        fizzBuzz(30);
        stringFrequency("hello world");
        twoSum(twoSumArr, 9);
        
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║  INTERVIEW TIPS                        ║");
        System.out.println("╠════════════════════════════════════════╣");
        System.out.println("║ 1. Nested loops: O(n²) time complexity ║");
        System.out.println("║ 2. Two-pointer: O(n) time complexity   ║");
        System.out.println("║ 3. Always reset counters in loops     ║");
        System.out.println("║ 4. Check conditions in RIGHT order    ║");
        System.out.println("║ 5. Short-circuit: || and && stop early║");
        System.out.println("╚════════════════════════════════════════╝");
    }
}
