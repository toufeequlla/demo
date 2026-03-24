package com.example;

public class pTwoSumNoDuplicates {

    public static void sumPair(int[] arr, int target) {
        try {
            // VALIDATION: Check if array is valid
            if (arr == null) {
                throw new IllegalArgumentException("Array cannot be null!");
            }
            
            if (arr.length < 2) {
                throw new IllegalArgumentException("Array must have at least 2 elements!");
            }
            
            int n = arr.length;
            boolean found = false;
            
            System.out.println("Looking for pairs that sum to " + target + ":");
            
            // MAIN LOGIC: Find pairs
            for (int i = 0; i < n; i++) {
                for (int j = i + 1; j < n; j++) {
                    if (arr[i] + arr[j] == target) {
                        System.out.println(arr[i] + " + " + arr[j] + " = " + target);
                        found = true;
                    }
                }
            }
            
            if (!found) {
                System.out.println("No pairs found!");
            }
            
        } catch (IllegalArgumentException e) {
            // Handle invalid input
            System.out.println("❌ Error: " + e.getMessage());
        } catch (Exception e) {
            // Handle unexpected errors
            System.out.println("❌ Unexpected error: " + e.getMessage());
        }
    }
public static void main(String[] args) {
    int arr[] = {1,2,3,4,5,6,7,8,9,10};
    int target ="";
    sumPair(arr, target);
}
}