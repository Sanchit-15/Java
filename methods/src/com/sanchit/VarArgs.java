package com.sanchit;


import java.util.Arrays;

public class VarArgs {
    public static void main(String[] args) {
//        fun(2,3,45,6,77); array is called
        multiple(1,2,"Sanchit","Rahul");
    }
//    static void fun(int ...v){//int array and no limit of numbers
//        System.out.println(Arrays.toString(v));
//    }
    static void multiple(int a,int b, String ...v){
        System.out.println(""+a+b+" "+Arrays.toString(v));
    }
}
