package com.example;

public class BubbleSort {
    /**
     * CONCEPT: Bubble Sort - simplest sorting algorithm
     * 
     * How it works:
     * 1. Compare adjacent elements
     * 2. If left > right, swap them
     * 3. Repeat until array is sorted
     * 4. Like bubbles rising - largest elements "bubble up" to the end
     * 
     * Time Complexity: O(n²) - slow but easy to understand
     * Space Complexity: O(1) - in-place sorting
     * 
     * Why it matters:
     * - Not efficient for real use, but shows you understand:
     *   - Nested loops
     *   - Element swapping
     *   - Comparison logic
     * 
     * Example: [64, 34, 25, 12, 22]
     * Pass 1: Compare adjacent pairs, swap if needed
     *   - 64>34: swap -> [34, 64, 25, 12, 22]
     *   - 64>25: swap -> [34, 25, 64, 12, 22]
     *   - 64>12: swap -> [34, 25, 12, 64, 22]
     *   - 64>22: swap -> [34, 25, 12, 22, 64] (64 at end)
     * Pass 2: Largest moves to second-last position
     *   - Continue until fully sorted
     */
    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        
        // OUTER LOOP: Number of passes
        for (int i = 0; i < n - 1; i++) {
            // INNER LOOP: Compare adjacent elements
            // (n - i - 1) because last i elements are already sorted
            for (int j = 0; j < n - i - 1; j++) {
                // Compare adjacent elements
                if (arr[j] > arr[j + 1]) {
                    // Swap them
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    public static void main(String[] args) {
        int[] arr = {64, 34, 25, 12, 22};
        
        System.out.println("Original array:");
        printArray(arr);
        
        bubbleSort(arr);
        
        System.out.println("\nSorted array:");
        printArray(arr);
        // Expected: [12, 22, 25, 34, 64]
        
        System.out.println("\n--- Test 2 ---");
        int[] arr2 = {5, 2, 8, 1, 9};
        System.out.println("Original: ");
        printArray(arr2);
        bubbleSort(arr2);
        System.out.println("Sorted: ");
        printArray(arr2);
        // Expected: [1, 2, 5, 8, 9]
    }

    // Helper method to print array
    public static void printArray(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}
