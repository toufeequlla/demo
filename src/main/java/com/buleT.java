package com;

import java.util.Arrays;

public class buleT {
    
    public int  bule(int arr[]){

        int n = arr.length;
        for(int i  =0; i < n-1;i++){

            for (int j=0; j<n-i-1;j++){
                if(arr[j]>arr[j+1]){
                    int temp =arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]= temp;
                }
                
            }
       
        }
       return arr[0];
    }

    public static void main (String [] args){
        int arr [] ={23,45,78,94,1};
            buleT bullBuleT = new buleT();
            bullBuleT.bule(arr);
System.out.println("the smallest number is "+arr[0]);
System.out.println("the largest number is "+arr[arr.length - 1]);
System.out.println(Arrays.toString(arr));
for (int i=0;i<arr.length;i++){
    System.out.println(arr[i] + " ");
    }
    }

}
