package com.example;

public class max {

    public static void maxNumber(int arr[]){

        int n =arr.length;
        int max = arr[0];
        for (int i =1; i<n;i++){
            if (arr[i]>max){
                max = arr[i];       


    }
    
}
System.out.println("Maximum number: " +max);
    }

    public static void main(String[] args) {
        int arr [] = {1,2,3,4,5,6,7,8,9,10};
        maxNumber(arr);
    }
}

