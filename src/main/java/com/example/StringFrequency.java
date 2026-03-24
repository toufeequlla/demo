package com.example;

import java.util.HashMap;

public class StringFrequency {
    /**
     * CONCEPT: HashMap with String keys (not just integers)
     * Same principle as FindDuplicates, but for Strings
     * 
     * WHY: Tests if you understand HashMap works with any data type
     */
    public static void main(String[] args) {
        String[] fruits = {"apple", "banana", "apple", "cherry", "banana", "apple"};
        
        // STEP 1: Create HashMap to count frequencies
        HashMap<String, Integer> map = new HashMap<>();
        
        // STEP 2: Iterate through array and count
        for (String fruit : fruits) {
            map.put(fruit, map.getOrDefault(fruit, 0) + 1);
        }
        
        // STEP 3: Print frequencies
        System.out.println("Fruit Frequencies:");
        for (String key : map.keySet()) {
            System.out.println(key + " : " + map.get(key));
        }
        // Expected output:
        // apple : 3
        // banana : 2
        // cherry : 1
        
        System.out.println("\n--- Test 2: Words ---");
        String[] words = {"the", "quick", "brown", "fox", "the", "fox"};
        HashMap<String, Integer> wordMap = new HashMap<>();
        for (String word : words) {
            wordMap.put(word, wordMap.getOrDefault(word, 0) + 1);
        }
        for (String key : wordMap.keySet()) {
            System.out.println(key + " : " + wordMap.get(key));
        }
    }
}
