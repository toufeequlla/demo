package com.example;

public class dup {
    public static void findDuplicates(int arr[]){
        System.out.println("Duplicates:");
        
        for(int i = 0; i < arr.length; i++) {
            int count = 1;  // ✅ RESET for each number
            
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    count++;
                }
            }
            
            // ✅ Print only first occurrence and if it's a duplicate
            if (count > 1 && (i == 0 || arr[i] != arr[i-1])) {
                System.out.println(arr[i] + " appears " + count + " times");
            }
        }
    }

    public static void main(String[] args) {
        int arr [] = {1,2,3,4,5,6,7,8,9,10,1,2,3};
        findDuplicates(arr);
    }
}

