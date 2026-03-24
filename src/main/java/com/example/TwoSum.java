package com.example;

import java.util.HashMap;

public class TwoSum {
    /**
     * CONCEPT: HashMap for fast lookup
     * Problem: Given array and target sum, find two numbers that add up to target
     * 
     * Brute force approach: O(n²) - check every pair
     * Smart approach: O(n) - use HashMap
     * 
     * Logic:
     * For each number in array:
     *   - Calculate complement = target - current_number
     *   - Check if complement already exists in HashMap
     *   - If YES: found the pair!
     *   - If NO: add current number to HashMap
     * 
     * Example: arr = [2, 7, 11, 15], target = 9
     * i=0: num=2, complement=7, map is empty, add 2
     * i=1: num=7, complement=2, map has 2! FOUND: 2+7=9
     */
    public static void twoSum(int[] arr, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();
        
        for (int i = 0; i < arr.length; i++) {
            int complement = target - arr[i];
            
            // Check if complement exists in map
            if (map.containsKey(complement)) {
                System.out.println("Pair found: " + complement + " + " + arr[i] + " = " + target);
                return;
            }
            
            // Add current number to map with its index
            map.put(arr[i], i);
        }
        
        System.out.println("No pair found");
    }

    public static void main(String[] args) {
        int[] arr = {2, 7, 11, 15};
        twoSum(arr, 9);   // Should find 2 + 7 = 9
        
        System.out.println("---");
        int[] arr2 = {3, 2, 4};
        twoSum(arr2, 6);  // Should find 2 + 4 = 6
        
        System.out.println("---");
        int[] arr3 = {1, 5, 7};
        twoSum(arr3, 20); // Should print "No pair found"
    }
}
