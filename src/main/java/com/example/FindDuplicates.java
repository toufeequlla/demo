package com.example;

import java.util.HashMap;

public class FindDuplicates {
    /**
     * CONCEPT: HashMap for counting occurrences
     * HashMap = key -> value mapping (like a dictionary)
     * 
     * Logic:
     * 1. For each number, store its count in HashMap
     * 2. If number already exists, increment count
     * 3. If not exists, start with 1
     * 4. Print all numbers with count > 1
     * 
     * WHY: HashMap is used in 80% of interview questions
     * - Lookup is O(1) - instant
     * - Perfect for counting and finding duplicates
     * 
     * Key method: map.getOrDefault(key, 0)
     * - Returns value if key exists
     * - Returns default (0) if key doesn't exist
     */
    public static void findDuplicates(int[] arr) {
        HashMap<Integer, Integer> map = new HashMap<>();
        
        // STEP 1: Count occurrences of each number
        for (int num : arr) {
            if (map.containsKey(num)) {
                map.put(num, map.get(num) + 1);  // Key exists, increment count
            } else {
                map.put(num, 1);  // Key doesn't exist, start with 1
            }
        }
        
        // STEP 2: Print numbers that appear more than once
        System.out.println("Duplicates:");
        for (int key : map.keySet()) {
            if (map.get(key) > 1) {
                System.out.println(key + " appears " + map.get(key) + " times");
            }
        }
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 2, 4, 3, 5};
        findDuplicates(arr);
        // Expected output:
        // Duplicates:
        // 2 appears 2 times
        // 3 appears 2 times
        
        System.out.println("\n--- Test 2 ---");
        int[] arr2 = {5, 5, 5, 10, 10};
        findDuplicates(arr2);
        // Expected output:
        // Duplicates:
        // 5 appears 3 times
        // 10 appears 2 times
    }
}
