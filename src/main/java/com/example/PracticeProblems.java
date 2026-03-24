package com.example;

/**
 * INTERVIEW PRACTICE PROBLEMS
 * Solve these before your interview!
 * Each combines 2-3 concepts
 */

public class PracticeProblems {
    
    // ========== PROBLEM 1 ==========
    // Find all pairs that sum to target, AVOID duplicates
    // Input: [1, 5, 7, -1, 5], target = 6
    // Output: 
    //   1 + 5 = 6
    //   7 + (-1) = 6
    // DON'T print: 5 + 1 = 6 (already found as 1 + 5)
    public static void problem1_TwoSumNoDuplicates(int[] arr, int target) {
        System.out.println("\n=== PROBLEM 1: Two Sum (No Duplicate Pairs) ===");
        System.out.println("Array: " + java.util.Arrays.toString(arr) + ", Target: " + target);
        
        // TODO: Implement this
        // Hint: Use nested loops with j = i + 1
        
    }
    
    // ========== PROBLEM 2 ==========
    // Count how many numbers are palindromes (single digit numbers are palindromes)
    // Input: [121, 123, 111, 5]
    // Output: 3 (121 is palindrome, 111 is palindrome, 5 is palindrome)
    public static void problem2_CountPalindromeNumbers(int[] arr) {
        System.out.println("\n=== PROBLEM 2: Count Palindrome Numbers ===");
        System.out.println("Array: " + java.util.Arrays.toString(arr));
        
        // TODO: Implement this
        // Hint: Convert number to string, use two-pointer technique
        
    }
    
    // ========== PROBLEM 3 ==========
    // Find the element that appears exactly ONCE (others appear twice)
    // Input: [4, 4, 2, 2, 5, 5, 7]
    // Output: 7
    public static void problem3_FindSingleElement(int[] arr) {
        System.out.println("\n=== PROBLEM 3: Find Single Element ===");
        System.out.println("Array: " + java.util.Arrays.toString(arr));
        
        // TODO: Implement this
        // Hint: Use nested loops to count each element
        
    }
    
    // ========== PROBLEM 4 ==========
    // Check if array is sorted AND find the max
    // Input: [1, 3, 5, 7, 9]
    // Output: Array is sorted, Max = 9
    // Input: [1, 5, 3, 7]
    // Output: Array is NOT sorted, Max = 7
    public static void problem4_CheckSortedAndFindMax(int[] arr) {
        System.out.println("\n=== PROBLEM 4: Check Sorted + Find Max ===");
        System.out.println("Array: " + java.util.Arrays.toString(arr));
        
        if (arr.length == 0) {
            System.out.println("Array is empty!");
            return;
        }
        
        int max = arr[0];  // Start with first element
        boolean isSorted = true;  // Assume sorted
        
        // SINGLE LOOP: Check both conditions at once
        for (int i = 1; i < arr.length; i++) {
            // Check if array is NOT sorted (element less than previous)
            if (arr[i] < arr[i-1]) {
                isSorted = false;
            }
            
            // Find maximum element
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        
        // Print results
        if (isSorted) {
            System.out.println("✅ Array is SORTED (ascending)");
        } else {
            System.out.println("❌ Array is NOT sorted");
        }
        
        System.out.println("Maximum: " + max);
    }
    
    // ========== PROBLEM 5 ==========
    // Find all triplets that sum to target (3-pointer problem!)
    // Input: [1, 0, -1, 0, -2, 2], target = 0
    // Output:
    //   -2 + 0 + 2 = 0
    //   -2 + -1 + 1 = 0? No, that's -2 not 0. Try again!
    public static void problem5_ThreeSum(int[] arr, int target) {
        System.out.println("\n=== PROBLEM 5: Three Sum ===");
        System.out.println("Array: " + java.util.Arrays.toString(arr) + ", Target: " + target);
        
        // TODO: Implement this
        // Hint: Triple nested loops! Very O(n³) but good practice
        
    }
    
    // ========== PROBLEM 6 ==========
    // Count consonants (not vowels) in a string
    // Input: "hello world"
    // Output: h, l, l, w, r, l, d = 7
    public static void problem6_CountConsonants(String str) {
        System.out.println("\n=== PROBLEM 6: Count Consonants ===");
        System.out.println("String: \"" + str + "\"");
        
        int count = 0;
        String consonants = "";
        String vowels = "aeiou";  // Only lowercase vowels (we'll convert to lowercase)
        
        // Convert string to lowercase and split into character array
        // Example: "hello world" → ["h", "e", "l", "l", "o", " ", "w", "o", "r", "l", "d"]
        String[] chars = str.toLowerCase().split("");
        
        // Loop through each character
        for (String charStr : chars) {
            // Check if it's a letter (not a space or special character)
            if (charStr.length() > 0 && Character.isLetter(charStr.charAt(0))) {
                // Check if it's NOT in the vowels list
                if (vowels.indexOf(charStr) == -1) {
                    consonants += charStr + ", ";
                    count++;
                }
            }
        }
        
        // Remove trailing ", " for clean output
        if (consonants.length() > 0) {
            consonants = consonants.substring(0, consonants.length() - 2);
        }
        
        System.out.println(consonants + " = " + count);
    }
    
    // ========== PROBLEM 7 ==========
    // Find second largest element
    // Input: [1, 9, 3, 9, 5]
    // Output: 5
    // Input: [5, 5, 5, 5]
    // Output: 5 (or -1 if no distinct second largest)
    public static void problem7_SecondLargest(int[] arr) {
        System.out.println("\n=== PROBLEM 7: Second Largest ===");
        System.out.println("Array: " + java.util.Arrays.toString(arr));
        
        if (arr.length < 2) {
            System.out.println("Array needs at least 2 elements");
            return;
        }
        
        int max = arr[0];
        int secondMax = Integer.MIN_VALUE;
        
        // First loop: Find the maximum element
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        
        // Second loop: Find second largest (NOT equal to max)
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != max && arr[i] > secondMax) {
                secondMax = arr[i];
            }
        }
        
        // Check if second largest exists
        if (secondMax == Integer.MIN_VALUE) {
            System.out.println("No distinct second largest (all elements are the same)");
        } else {
            System.out.println("Second Largest: " + secondMax);
        }
    }
    
    // ========== PROBLEM 8 ==========
    // Check if string has balanced parentheses
    // Input: "(())"
    // Output: YES
    // Input: "(()"
    // Output: NO
    public static void problem8_BalancedParentheses(String str) {
        System.out.println("\n=== PROBLEM 8: Balanced Parentheses ===");
        System.out.println("String: \"" + str + "\"");
        
        // TODO: Implement this
        // Hint: Counter increases for (, decreases for )
        // At any point counter should NOT go negative
        // Final counter should be 0
        
    }
    
    // ========== PROBLEM 9 ==========
    // Remove duplicates from array (preserve order)
    // Input: [1, 2, 2, 3, 1, 4]
    // Output: [1, 2, 3, 4]
    public static void problem9_RemoveDuplicates(int[] arr) {
        System.out.println("\n=== PROBLEM 9: Remove Duplicates ===");
        System.out.println("Array: " + java.util.Arrays.toString(arr));
        
        int[] result = new int[arr.length];
        int count = 0;
        
        // Outer loop: For each element in original array
        for (int i = 0; i < arr.length; i++) {
            boolean isDuplicate = false;
            
            // Inner loop: Check if element already exists in result array
            for (int j = 0; j < count; j++) {
                if (arr[i] == result[j]) {
                    isDuplicate = true;
                    break;  // Found duplicate, no need to check further
                }
            }
            
            // If NOT a duplicate, add to result array
            if (!isDuplicate) {
                result[count] = arr[i];
                count++;
            }
        }
        
        // Create final array with exactly 'count' unique elements
        int[] finalResult = new int[count];
        for (int i = 0; i < count; i++) {
            finalResult[i] = result[i];
        }
        
        System.out.println("Result: " + java.util.Arrays.toString(finalResult));
    }
    
    // ========== PROBLEM 10 ==========
    // Find longest substring without repeating characters
    // Input: "abcabcbb"
    // Output: 3 (for "abc")
    // Input: "au"
    // Output: 2
    public static void problem10_LongestSubstring(String str) {
        System.out.println("\n=== PROBLEM 10: Longest Substring (No Repeats) ===");
        System.out.println("String: \"" + str + "\"");
        
        int maxLength = 0;           // Longest length found so far
        String longestSubstring = "";  // The longest substring itself
        
        // ===== OUTER LOOP: Try each starting position =====
        for (int i = 0; i < str.length(); i++) {
            String current = "";  // Build substring starting at position i
            
            System.out.println("\nStarting at position " + i + " (character '" + str.charAt(i) + "'):");
            
            // ===== INNER LOOP: Expand substring =====
            for (int j = i; j < str.length(); j++) {
                char c = str.charAt(j);  // Get current character
                System.out.println("  Checking character '" + c + "'");
                
                // STEP 1: Search for character in current substring
                int foundPosition = current.indexOf(c);
                
                // STEP 2: Check if character already exists
                if (foundPosition != -1) {
                    // Character found! Stop expanding
                    System.out.println("    ✗ Character '" + c + "' already exists at position " + foundPosition + " → STOP");
                    break;
                }
                
                // STEP 3: Add character to current substring
                current = current + c;
                System.out.println("    ✓ Add '" + c + "' → current = \"" + current + "\"");
                
                // STEP 4: Check if this is the longest so far
                if (current.length() > maxLength) {
                    maxLength = current.length();
                    longestSubstring = current;
                    System.out.println("      ★ NEW LONGEST: \"" + longestSubstring + "\" (length=" + maxLength + ")");
                }
            }
        }
        
        System.out.println("\n✓ RESULT: \"" + longestSubstring + "\" with length " + maxLength);
    }
    
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║     INTERVIEW PRACTICE PROBLEMS        ║");
        System.out.println("║     Try to solve all 10!              ║");
        System.out.println("╚════════════════════════════════════════╝");
        
        // Test cases
        problem1_TwoSumNoDuplicates(new int[]{1, 5, 7, -1, 5}, 6);
        problem2_CountPalindromeNumbers(new int[]{121, 123, 111, 5});
        problem3_FindSingleElement(new int[]{4, 4, 2, 2, 5, 5, 7});
        problem4_CheckSortedAndFindMax(new int[]{1, 3, 5, 7, 9});
        problem5_ThreeSum(new int[]{1, 0, -1, 0, -2, 2}, 0);
        problem6_CountConsonants("hello world");
        problem7_SecondLargest(new int[]{1, 9, 3, 9, 5});
        problem8_BalancedParentheses("(())");
        problem9_RemoveDuplicates(new int[]{1, 2, 2, 3, 1, 4});
        problem10_LongestSubstring("abcabcbb");
        
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║  HINTS PROVIDED - IMPLEMENT ABOVE!      ║");
        System.out.println("║  Look at INTERVIEW_GUIDE.md for help   ║");
        System.out.println("╚════════════════════════════════════════╝");
    }
}
