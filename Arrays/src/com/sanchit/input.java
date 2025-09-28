package com.sanchit;
//import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Scanner;


public class input {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
//        int[] arr=new int[5];
//        for(int i=0;i<arr.length;i++){
//            arr[i]=in.nextInt();
//        }
//        for (int j : arr) {//for every element in array,print the element
//            System.out.println(j);//here num represents element of the array
//        }

        String[] str=new String[4];
        for (int i=0;i<str.length;i++){
            str[i]=in.next();
        }
        str[1]="Kunal";
        System.out.println(Arrays.toString(str));//convert array to string and then print the string


    }
}
