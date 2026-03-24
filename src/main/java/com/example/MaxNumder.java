package com.example;

public class MaxNumder {
    public static int findMax(int[] arr) {
        // CONCEPT: Linear scan - O(n) time complexity
        // Assume first element is max, then compare all others
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }

    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50};
        System.out.println("The maximum number is: " + findMax(arr)); // 50
        
        // Test with different array
        int[] arr2 = {5, 2, 8, 1, 9};
        System.out.println("Max of second array: " + findMax(arr2)); // 9
    }
}
