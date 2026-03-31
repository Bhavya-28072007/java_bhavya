package com.java_bhavya;
import java.util.Arrays;
public class bubblesort1{
    public static void main(String[] args) {
        int[] arr={3,2,4,8,1};
        for(int i=0;i<5;i++){
            for(int j=1;j<(5-i);j++){
                if(arr[j]<arr[j-1]){
                    int temp=arr[j];
                    arr[j]=arr[j-1];
                    arr[j-1]=temp;
                }

            }
        }
        System.out.println(Arrays.toString(arr));
    }
}