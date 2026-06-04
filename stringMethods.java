package src.com.java_bhavya;

import java.util.Arrays;
import java.util.Locale;

public class stringMethods {
    public static void main(String[] args) {
        String name = "BHAVYA mittal";
        System.out.println(Arrays.toString(name.toCharArray()));//THE STRING CONVERTS INTO AN ARRAY
        System.out.println(name.toLowerCase());//changes the whole string into lowercase but it doesnt changes the original string
        System.out.println(name.indexOf('m'));//prints the index of the mentioned character present in the string

    }
}