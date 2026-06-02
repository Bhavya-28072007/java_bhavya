package com.java_bhavya;
public class comparison {
    public static void main(String[] args) {
        //using == comparator
        String a = "BHAVYA";
        String b = "BHAVYA";
        System.out.println(a==b);//it will print true here as a string pool is created and both variables are pointing to same object

        String name1 = new String("BHAVYA");
        String name2= new String("BHAVYA");
        System.out.println(name1==name2);//it will print false as 2 new objects are created and each varible points each object seperately
        //USING .equals() method

        System.out.println(name1.equals(name2));//now it will print true as both variables has same value irrespective of the memory storage

        //if strings are changed
        String name3 = new String("BHAVYA");
        String name4= new String("BHAVYA        ");
        System.out.println(name3.equals(name4));//it should print false as the value is changed
    }
}