package com.java_bhavya;

import java.util.Arrays;

public class tostringmethod {
    public static void main(String[] args) {

        System.out.println(new int[]{2,3,4,5});//the tostring method from the back code is running and its not prinitng the original value

        System.out.println(Arrays.toString(new int[]{2,3,4,5}));// this will print the array as its own tostring funtion is called
    }
}