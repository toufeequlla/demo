package com.example;

public class SimpleDuplicates {
    /**
     * Find duplicates using NESTED LOOPS (no HashMap)
     * 
     * How it works:
     * 1. Outer loop: Go through each number
     * 2. Inner loop: Count how many times it appears after it
     * 3. If count > 1, print it
     */
    public static void findDuplicates(int[] arr) {
        System.out.println("Duplicates:");
        
        // Outer loop: Check each number
        for (int i = 0; i < arr.length; i++) {
            int count = 1;  // Start with 1 (the number itself)
            
            // Inner loop: Count occurrences after position i
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    count++;  // Found a match
                }
            }
            
            // Only print if:
            // 1. It's a duplicate (count > 1)
            // 2. AND we haven't printed it before
            if (count > 1 && (i == 0 || arr[i] != arr[i-1])) {
                System.out.println(arr[i] + " appears " + count + " times");
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Test 1 ===");
        int[] arr = {1, 2, 3, 2, 4, 3, 5};
        findDuplicates(arr);
        // Output:
        // 2 appears 2 times
        // 3 appears 2 times
        
        System.out.println("\n=== Test 2 ===");
        int[] arr2 = {5, 5, 5, 10, 10};
        findDuplicates(arr2);
        // Output:
        // 5 appears 3 times
        // 10 appears 2 times
        
        System.out.println("\n=== Test 3 ===");
        int[] arr3 = {1, 1, 1, 1};
        findDuplicates(arr3);
        // Output:
        // 1 appears 4 times
    }
}
