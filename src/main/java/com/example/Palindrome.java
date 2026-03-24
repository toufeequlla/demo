package com.example;

public class Palindrome {
    /**
     * CONCEPT: Two-pointer technique
     * Start from both ends, move towards center
     * If any pair doesn't match -> NOT a palindrome
     * 
     * Examples:
     * "racecar" -> YES (r==r, a==a, c==c)
     * "hello" -> NO (h != o)
     * "a" -> YES (single char)
     * "ab" -> NO (a != b)
     * 
     * WHY: Tests two-pointer technique (very common in interviews)
     */
    public static boolean isPalindrome(String str) {
        // STEP 1: Start from both ends
        int left = 0;
        int right = str.length() - 1;
        
        // STEP 2: Move inward, checking each pair
        while (left < right) {
            if (str.charAt(left) != str.charAt(right)) {
                return false; // Found mismatch
            }
            left++;  // Move right from left side
            right--; // Move left from right side
        }
        
        // STEP 3: If loop completes, it's a palindrome
        return true;
    }

    public static void main(String[] args) {
        // Test cases
        System.out.println("'racecar' is palindrome: " + isPalindrome("racecar")); // true
        System.out.println("'hello' is palindrome: " + isPalindrome("hello"));     // false
        System.out.println("'a' is palindrome: " + isPalindrome("a"));             // true
        System.out.println("'ab' is palindrome: " + isPalindrome("ab"));           // false
        System.out.println("'madam' is palindrome: " + isPalindrome("madam"));     // true
        System.out.println("'step on no pets' (ignoring spaces) note: this fails because we didn't remove spaces"); // false
    }
}
